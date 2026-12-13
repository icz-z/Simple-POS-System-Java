package com.mycompany.groubprojectlast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * الصنف DatabaseManager: مسؤول عن الاتصال بقاعدة البيانات (MySQL عبر JDBC)
 * وإنشاء الجداول وتنفيذ أوامر SQL (إضافة، تعديل، بحث، استعلام، حذف).
 */
public class DatabaseManager {

    // Database connection configuration (reads from environment variables with local defaults)
    private static final String DB_NAME = "pos_system";
    private static final String SERVER_URL = System.getenv("POS_DB_URL") != null
            ? System.getenv("POS_DB_URL") : "jdbc:mysql://localhost:3306/";
    private static final String DB_USER = System.getenv("POS_DB_USER") != null
            ? System.getenv("POS_DB_USER") : "root";
    private static final String DB_PASSWORD = System.getenv("POS_DB_PASSWORD") != null
            ? System.getenv("POS_DB_PASSWORD") : "";

    private Connection connection;

    // ---------- الاتصال ----------

    // المشيد: يفتح الاتصال وينشئ الجداول إذا لم تكن موجودة
    /**
     * المشيد: يفتح الاتصال بخادم MySQL وينشئ قاعدة البيانات والجداول تلقائياً إذا لم تكن موجودة.
     */
    public DatabaseManager() throws SQLException {
        connect();
        createTables();
    }

    // فتح الاتصال بقاعدة البيانات عبر JDBC (وإنشاء قاعدة البيانات إذا لم تكن موجودة)
    /**
     * دالة تنشئ الاتصال بخادم قواعد البيانات MySQL عبر JDBC وتنشئ قاعدة البيانات pos_system عند الحاجة.
     */
    private void connect() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found. Add mysql-connector-j jar to Libraries.", e);
        }

        // الخطوة 1: الاتصال بالسيرفر وإنشاء قاعدة البيانات إن لم تكن موجودة
        Connection serverConn = DriverManager.getConnection(SERVER_URL, DB_USER, DB_PASSWORD);
        Statement st = serverConn.createStatement();
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
        st.close();
        serverConn.close();

        // الخطوة 2: الاتصال بقاعدة البيانات نفسها
        connection = DriverManager.getConnection(SERVER_URL + DB_NAME, DB_USER, DB_PASSWORD);
    }

    // إنشاء الجداول الثلاثة المترابطة
    /**
     * دالة تنشئ الجداول الثلاثة الأساسية في قاعدة البيانات (المنتجات، العملاء، والطلبات) مع ربطها بالمفاتيح الخارجية.
     */
    private void createTables() throws SQLException {
        Statement st = connection.createStatement();
        st.execute("CREATE TABLE IF NOT EXISTS Products_Table ("
                + "product_id INT PRIMARY KEY AUTO_INCREMENT, "
                + "product_name VARCHAR(100) NOT NULL, "
                + "price DOUBLE NOT NULL, "
                + "image_path VARCHAR(255)) ENGINE=InnoDB");
        
        st.execute("CREATE TABLE IF NOT EXISTS Customers_Table ("
                + "customer_id INT PRIMARY KEY AUTO_INCREMENT, "
                + "customer_name VARCHAR(100) NOT NULL, "
                + "phone_number VARCHAR(20) NOT NULL) ENGINE=InnoDB");

        st.execute("CREATE TABLE IF NOT EXISTS Orders_Table ("
                + "order_id INT PRIMARY KEY AUTO_INCREMENT, "
                + "customer_id INT NOT NULL, "
                + "total_amount DOUBLE NOT NULL, "
                + "payment_method VARCHAR(30) NOT NULL, "
                + "FOREIGN KEY (customer_id) REFERENCES Customers_Table(customer_id)) ENGINE=InnoDB");

        st.close();
    }

    // إغلاق الاتصال عند إغلاق البرنامج
    /**
     * دالة تغلق الاتصال بقاعدة البيانات بأمان عند إغلاق البرنامج لتحرير الموارد.
     */
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.out.println("Error closing database: " + e.getMessage());
        }
    }

    // ---------- الإضافة ----------

    // إضافة منتج جديد، وإذا كان موجوداً مسبقاً بنفس الاسم ترجع رقمه بدون تكرار
    /**
     * دالة تضيف منتجاً جديداً إلى جدول المنتجات، وإذا كان موجوداً مسبقاً بنفس الاسم تعيد رقمه دون تكرار.
     */
    public int addProduct(Product product) throws SQLException {
        String checkSql = "SELECT product_id FROM Products_Table WHERE product_name = ?";
        PreparedStatement checkPs = connection.prepareStatement(checkSql);
        checkPs.setString(1, product.getProductName());
        ResultSet rs = checkPs.executeQuery();
        if (rs.next()) {
            int existingId = rs.getInt("product_id");
            rs.close();
            checkPs.close();
            product.setProductId(existingId);
            return existingId;
        }
        rs.close();
        checkPs.close();

        String sql = "INSERT INTO Products_Table (product_name, price, image_path) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, product.getProductName());
        ps.setDouble(2, product.getPrice());
        ps.setString(3, product.getImagePath());
        ps.executeUpdate();
        int id = readGeneratedKey(ps);
        ps.close();
        product.setProductId(id);
        return id;
    }
    // التحقق من وجود منتج بنفس الاسم مسبقاً في قاعدة البيانات
    /**
     * دالة تتحقق مما إذا كان هناك منتج مسجل مسبقاً في قاعدة البيانات بنفس الاسم.
     */
    public boolean isProductExists(String productName) throws SQLException {
        String sql = "SELECT product_id FROM Products_Table WHERE product_name = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, productName.trim());
        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();
        rs.close();
        ps.close();
        return exists;
    }

    // إضافة عميل جديد، وترجع رقمه التلقائي
    /**
     * دالة تضيف بيانات عميل جديد إلى جدول العملاء وتعيد الرقم التعريفي المُولّد تلقائياً له.
     */
    public int addCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO Customers_Table (customer_name, phone_number) VALUES (?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, customer.getName());
        ps.setString(2, customer.getPhone());
        ps.executeUpdate();
        int id = readGeneratedKey(ps);
        ps.close();
        customer.setCustomerId(id);
        return id;
    }

    // إضافة طلب، وترجع رقم الطلب
    /**
     * دالة تسجل طلباً جديداً في جدول الطلبات وتربطه برقم العميل وتعيد رقم الطلب المُولّد.
     */
    public int addOrder(int customerId, double totalAmount, String paymentMethod) throws SQLException {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment method must not be empty");
        }
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Total amount must not be negative");
        }
        String sql = "INSERT INTO Orders_Table (customer_id, total_amount, payment_method) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1, customerId);
        ps.setDouble(2, totalAmount);
        ps.setString(3, paymentMethod.trim());
        ps.executeUpdate();
        int id = readGeneratedKey(ps);
        ps.close();
        return id;
    }

    // حفظ طلب كامل من السلة لعميل موجود
    /**
     * دالة تحفظ طلباً كاملاً انطلاقاً من بيانات العميل ومحتويات السلة وطريقة الدفع المختارة.
     */
    public int saveOrder(Customer customer, Cart cart, String paymentMethod) throws SQLException {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        return addOrder(customer.getCustomerId(), cart.calculateTotal(), paymentMethod);
    }

    // قراءة الرقم التلقائي الذي أنشأته قاعدة البيانات
    /**
     * دالة مساعدة تقرأ وتعيد الرقم التعريفي المُولّد تلقائياً (Auto Increment) بعد تنفيذ عملية الإدخال.
     */
    private int readGeneratedKey(PreparedStatement ps) throws SQLException {
        ResultSet rs = ps.getGeneratedKeys();
        int id = 0;
        if (rs.next()) {
            id = rs.getInt(1);
        }
        rs.close();
        return id;
    }

    // ---------- التعديل والحذف (خاصة بلوحة الإدارة) ----------

    // تعديل بيانات منتج موجود في قاعدة البيانات
    /**
     * دالة تحدث بيانات منتج موجود في قاعدة البيانات (الاسم، السعر، أو مسار الصورة) بناءً على رقمه.
     */
    public boolean updateProduct(Product product) throws SQLException {
        String sql = "UPDATE Products_Table SET product_name = ?, price = ?, image_path = ? WHERE product_id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, product.getProductName());
        ps.setDouble(2, product.getPrice());
        ps.setString(3, product.getImagePath());
        ps.setInt(4, product.getProductId());
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    // حذف منتج من قاعدة البيانات برقم المنتج
    /**
     * دالة تحذف منتجاً من قاعدة البيانات نهائياً باستخدام رقمه التعريفي.
     */
    public boolean deleteProduct(int productId) throws SQLException {
        String sql = "DELETE FROM Products_Table WHERE product_id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, productId);
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    // حذف طلب من قاعدة البيانات برقم الطلب
    /**
     * دالة تحذف سجل طلب معين من قاعدة البيانات باستخدام رقم الطلب.
     */
    public boolean deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM Orders_Table WHERE order_id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, orderId);
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    // ---------- الاستعلام والبحث ----------

    // جلب كل المنتجات
    /**
     * دالة تجلب وتعيد قائمة بجميع المنتجات المخزنة في قاعدة البيانات.
     */
    public ArrayList<Product> getAllProducts() throws SQLException {
        ArrayList<Product> list = new ArrayList<Product>();
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery("SELECT product_id, product_name, price, image_path FROM Products_Table");
        while (rs.next()) {
            list.add(new Product(rs.getInt("product_id"), rs.getString("product_name"),
                    rs.getDouble("price"), rs.getString("image_path")));
        }
        rs.close();
        st.close();
        return list;
    }

    // البحث عن منتجات بالاسم (بحث جزئي)
    /**
     * دالة تبحث عن المنتجات التي يحتوي اسمها على الكلمة المفتاحية المدخلة وتعيدها في قائمة.
     */
    public ArrayList<Product> searchProductsByName(String keyword) throws SQLException {
        ArrayList<Product> list = new ArrayList<Product>();
        String sql = "SELECT product_id, product_name, price, image_path FROM Products_Table WHERE product_name LIKE ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, "%" + keyword.trim() + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(rs.getInt("product_id"), rs.getString("product_name"),
                    rs.getDouble("price"), rs.getString("image_path")));
        }
        rs.close();
        ps.close();
        return list;
    }

    // جلب كل العملاء
    /**
     * دالة تجلب وتعيد قائمة بجميع العملاء المسجلين في قاعدة البيانات.
     */
    public ArrayList<Customer> getAllCustomers() throws SQLException {
        ArrayList<Customer> list = new ArrayList<Customer>();
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery("SELECT customer_id, customer_name, phone_number FROM Customers_Table");
        while (rs.next()) {
            list.add(new Customer(rs.getInt("customer_id"), rs.getString("customer_name"), rs.getString("phone_number")));
        }
        rs.close();
        st.close();
        return list;
    }

    // البحث عن عميل برقم الجوال أو بجزء من الاسم
    /**
     * دالة تبحث عن العملاء بالاسم أو رقم الجوال باستخدام كلمة مفتاحية وتعيد النتائج في قائمة.
     */
    public ArrayList<Customer> searchCustomers(String keyword) throws SQLException {
        ArrayList<Customer> list = new ArrayList<Customer>();
        String sql = "SELECT customer_id, customer_name, phone_number FROM Customers_Table "
                + "WHERE customer_name LIKE ? OR phone_number LIKE ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        String pattern = "%" + keyword.trim() + "%";
        ps.setString(1, pattern);
        ps.setString(2, pattern);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Customer(rs.getInt("customer_id"), rs.getString("customer_name"), rs.getString("phone_number")));
        }
        rs.close();
        ps.close();
        return list;
    }

    // جلب عميل برقمه (ترجع null إذا لم يوجد)
    /**
     * دالة تجلب بيانات عميل محدد باستخدام رقمه التعريفي، وتعيد null إذا لم يتم العثور عليه.
     */
    public Customer getCustomerById(int customerId) throws SQLException {
        String sql = "SELECT customer_id, customer_name, phone_number FROM Customers_Table WHERE customer_id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, customerId);
        ResultSet rs = ps.executeQuery();
        Customer c = null;
        if (rs.next()) {
            c = new Customer(rs.getInt("customer_id"), rs.getString("customer_name"), rs.getString("phone_number"));
        }
        rs.close();
        ps.close();
        return c;
    }

   // جلب كل الطلبات مع اسم العميل ورقم جواله (JOIN بين جدولين)
    /**
     * دالة تجلب جميع الطلبات مع اسم العميل ورقم جواله عبر ربط جدول الطلبات بجدول العملاء (JOIN).
     */
    public ArrayList<Object[]> getAllOrders() throws SQLException {
        ArrayList<Object[]> rows = new ArrayList<Object[]>();
        String sql = "SELECT o.order_id, c.customer_name, c.phone_number, o.total_amount, o.payment_method "
                + "FROM Orders_Table o JOIN Customers_Table c ON o.customer_id = c.customer_id "
                + "ORDER BY o.order_id";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            rows.add(new Object[]{
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("phone_number"), 
                rs.getDouble("total_amount"),
                rs.getString("payment_method")
            });
        }
        rs.close();
        st.close();
        return rows;
    }

    // جلب طلبات عميل معين
    /**
     * دالة تجلب جميع الطلبات الخاصة بعميل معين بناءً على رقمه التعريفي.
     */
    public ArrayList<Object[]> getOrdersByCustomer(int customerId) throws SQLException {
        ArrayList<Object[]> rows = new ArrayList<Object[]>();
        String sql = "SELECT o.order_id, c.customer_name, o.total_amount, o.payment_method "
                + "FROM Orders_Table o JOIN Customers_Table c ON o.customer_id = c.customer_id "
                + "WHERE o.customer_id = ? ORDER BY o.order_id";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, customerId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            rows.add(new Object[]{rs.getInt("order_id"), rs.getString("customer_name"),
                rs.getDouble("total_amount"), rs.getString("payment_method")});
        }
        rs.close();
        ps.close();
        return rows;
    }
}
