package com.mycompany.groubprojectlast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * DatabaseManager class: Responsible for connecting to the MySQL database via JDBC,
 * creating tables, and executing SQL operations (insert, update, search, query, delete).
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

    // ---------- Connection ----------

    /**
     * Constructor: opens a connection to the MySQL server and creates the database
     * and required tables if they do not already exist.
     */
    public DatabaseManager() throws SQLException {
        connect();
        createTables();
    }

    /**
     * Establishes a JDBC connection to the MySQL server and creates the pos_system database if needed.
     */
    private void connect() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found. Add mysql-connector-j jar to Libraries.", e);
        }

        // Step 1: Connect to the MySQL server and create the database if it does not exist
        Connection serverConn = DriverManager.getConnection(SERVER_URL, DB_USER, DB_PASSWORD);
        Statement st = serverConn.createStatement();
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
        st.close();
        serverConn.close();

        // Step 2: Connect directly to the created database
        connection = DriverManager.getConnection(SERVER_URL + DB_NAME, DB_USER, DB_PASSWORD);
    }

    /**
     * Creates the three relational tables in the database (Products, Customers, and Orders)
     * linked via foreign keys.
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

    /**
     * Safely closes the database connection when the application shuts down to release resources.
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

    // ---------- Insert Operations ----------

    /**
     * Adds a new product to the Products table; if a product with the same name already exists,
     * returns its existing ID without creating a duplicate.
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

    /**
     * Checks whether a product with the given name already exists in the database.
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

    /**
     * Inserts a new customer into the Customers table and returns the auto-generated customer ID.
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

    /**
     * Inserts a new order into the Orders table linked to a customer ID and returns the generated order ID.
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

    /**
     * Saves a complete order using the customer record, shopping cart contents, and selected payment method.
     */
    public int saveOrder(Customer customer, Cart cart, String paymentMethod) throws SQLException {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        return addOrder(customer.getCustomerId(), cart.calculateTotal(), paymentMethod);
    }

    /**
     * Helper method that reads and returns the auto-incremented primary key generated by an INSERT statement.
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

    // ---------- Update and Delete Operations (Admin Dashboard) ----------

    /**
     * Updates an existing product's details (name, price, and image path) in the database by its ID.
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

    /**
     * Permanently deletes a product from the database by its product ID.
     */
    public boolean deleteProduct(int productId) throws SQLException {
        String sql = "DELETE FROM Products_Table WHERE product_id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, productId);
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    /**
     * Deletes an order record from the database by its order ID.
     */
    public boolean deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM Orders_Table WHERE order_id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, orderId);
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    // ---------- Query and Search Operations ----------

    /**
     * Retrieves and returns a list of all products stored in the database.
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

    /**
     * Searches for products whose names contain the given keyword (partial match).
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

    /**
     * Retrieves and returns a list of all customers registered in the database.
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

    /**
     * Searches for customers by name or phone number using a keyword and returns matching records.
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

    /**
     * Retrieves a specific customer by ID, or returns null if no match is found.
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

    /**
     * Retrieves all orders joined with customer names and phone numbers (INNER JOIN).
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

    /**
     * Retrieves all orders belonging to a specific customer by their customer ID.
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
