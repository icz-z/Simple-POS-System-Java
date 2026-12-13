package com.mycompany.groubprojectlast;

import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
/**
 * الصنف AdminProductsFrame: واجهة لوحة إدارة المتجر؛ تتيح للمدير إدارة المنتجات (إضافة، تعديل، حذف، استعراض) واستعراض سجل الطلبات المحفوظة وحذفها.
 */
public class AdminProductsFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminProductsFrame.class.getName());
    private MainFrame mainFrame;
    private DatabaseManager dbManager;


    
    /**
     * المشيد الافتراضي: يهيئ نافذة لوحة الإدارة ويتصل بقاعدة البيانات ويعرض جدولي المنتجات والطلبات.
     */
    public AdminProductsFrame() {
        initComponents();
        setSize(950, 620);
        setLocationRelativeTo(null); // توسيط النافذة في منتصف الشاشة
        setupTablesAlignment();      // توسيط النصوص داخل أعمدة الجداول

        
        try {
            dbManager = new DatabaseManager();
            loadProductsTable();
            loadOrdersTable();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "فشل الاتصال بقاعدة البيانات:\n" + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
        }
    }
        
        
        
    
    
   // المشيد المرتبط بالواجهة الرئيسية (للحفاظ على نفس الاتصال وتحديث المنتجات عند العودة)
    /**
     * المشيد المرتبط بالواجهة الرئيسية: يحافظ على نفس الاتصال بقاعدة البيانات لتحديث المنتجات في المتجر عند العودة.
     */
    public AdminProductsFrame(MainFrame mainFrame, DatabaseManager dbManager) {
        initComponents();
        setSize(950, 620);
        setLocationRelativeTo(null); // توسيط النافذة في منتصف الشاشة
        setupTablesAlignment();      // توسيط النصوص داخل أعمدة الجداول 
        this.mainFrame = mainFrame;
        this.dbManager = dbManager;
        setLocationRelativeTo(null);
        setupTablesAlignment();
        try {
            if (this.dbManager == null) {
                this.dbManager = new DatabaseManager();
            }
            loadProductsTable();
            loadOrdersTable();
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "فشل الاتصال بقاعدة البيانات:\n" + ex.getMessage(),
                    "خطأ", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    // توسيط النصوص داخل خلايا الجدولين
    /**
     * دالة تضبط محاذاة النصوص داخل جميع أعمدة جدولي المنتجات والطلبات لتكون في المنتصف.
     */
    private void setupTablesAlignment() {
        javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);

        for (int i = 0; i < tblProducts.getColumnCount(); i++) {
            tblProducts.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        for (int i = 0; i < tblOrders.getColumnCount(); i++) {
            tblOrders.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    // جلب وعرض المنتجات في جدول tblProducts باستخدام دوال Product الصحيحة لديك
    /**
     * دالة تجلب جميع المنتجات من قاعدة البيانات وتعرضها في جدول إدارة المنتجات.
     */
    private void loadProductsTable() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblProducts.getModel();
        model.setRowCount(0);

        try {
            java.util.ArrayList<Product> products = dbManager.getAllProducts();
            for (Product p : products) {
                model.addRow(new Object[]{
                    p.getProductId(),
                    p.getProductName(),
                    p.getPrice(),
                    p.getImagePath()
                });
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "خطأ في جلب المنتجات:\n" + ex.getMessage(),
                    "خطأ قاعدة البيانات", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    // جلب وعرض الطلبات المحفوظة في جدول tblOrders
    /**
     * دالة تجلب جميع الطلبات المسجلة مع بيانات العملاء وتعرضها في جدول سجل الطلبات.
     */
    private void loadOrdersTable() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblOrders.getModel();
        model.setRowCount(0);

        try {
            java.util.ArrayList<Object[]> orders = dbManager.getAllOrders();
            for (Object[] orderRow : orders) {
                model.addRow(orderRow);
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "خطأ في جلب الطلبات:\n" + ex.getMessage(),
                    "خطأ قاعدة البيانات", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    // مسح الحقول وإلغاء التحديد
    /**
     * دالة تفرغ حقول إدخال بيانات المنتج وتلغي تحديد الصف المختار في الجدول.
     */
    private void clearFields() {
        txtProductName.setText("");
        txtProductPrice.setText("");
        txtImagePath.setText("");
        tblProducts.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        topPanel = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        txtProductName = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtProductPrice = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtImagePath = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnAddProd = new javax.swing.JButton();
        btnEditProd = new javax.swing.JButton();
        btnDelProd = new javax.swing.JButton();
        btnClearFields = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        btnDeleteOrder = new javax.swing.JButton();
        btnRefreshOrders = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("إدارة المنتجات والطلبات - لوحة التحكم");
        getContentPane().setLayout(new java.awt.BorderLayout(0, 10));

        topPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 5, 12));
        topPanel.setToolTipText("");
        topPanel.setLayout(new java.awt.BorderLayout());

        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBack.setText("العودة للواجهة الرئيسية");
        btnBack.addActionListener(this::btnBackActionPerformed);
        topPanel.add(btnBack, java.awt.BorderLayout.WEST);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("لوحة إدارة المتجر (إضافة - تعديل - استعراض - حذف)");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        topPanel.add(jLabel1, java.awt.BorderLayout.CENTER);

        getContentPane().add(topPanel, java.awt.BorderLayout.NORTH);

        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jPanel1.setLayout(new java.awt.BorderLayout(0, 10));

        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "رقم المنتج", "اسم المنتج", "السعر (ريال)", "اسم ملف الصورة"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProducts.getTableHeader().setReorderingAllowed(false);
        tblProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblProducts);

        jPanel1.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.setLayout(new java.awt.BorderLayout(0, 8));

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("بيانات المنتج"));
        jPanel3.setLayout(new java.awt.GridLayout(3, 2, 8, 8));
        jPanel3.add(txtProductName);

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("اسم المنتج:");
        jPanel3.add(jLabel2);
        jPanel3.add(txtProductPrice);

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("السعر:");
        jLabel3.setToolTipText("");
        jPanel3.add(jLabel3);
        jPanel3.add(txtImagePath);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("اسم ملف الصورة (مثال: png.jpeg)");
        jPanel3.add(jLabel4);

        jPanel2.add(jPanel3, java.awt.BorderLayout.CENTER);

        btnAddProd.setText("إضافة منتج");
        btnAddProd.addActionListener(this::btnAddProdActionPerformed);
        jPanel4.add(btnAddProd);

        btnEditProd.setText("تعديل المحدد");
        btnEditProd.addActionListener(this::btnEditProdActionPerformed);
        jPanel4.add(btnEditProd);

        btnDelProd.setText("حذف المحدد");
        btnDelProd.addActionListener(this::btnDelProdActionPerformed);
        jPanel4.add(btnDelProd);

        btnClearFields.setText("مسح الحقول");
        btnClearFields.addActionListener(this::btnClearFieldsActionPerformed);
        jPanel4.add(btnClearFields);

        jPanel2.add(jPanel4, java.awt.BorderLayout.SOUTH);

        jPanel1.add(jPanel2, java.awt.BorderLayout.SOUTH);

        jTabbedPane1.addTab("إدارة المنتجات", jPanel1);

        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jPanel5.setLayout(new java.awt.BorderLayout(0, 10));

        tblOrders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "رقم الطلب", "اسم العميل", "رقم الجوال", "المبلغ الإجمالي", "طريقة الدفع"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblOrders.getTableHeader().setReorderingAllowed(false);
        tblOrders.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblOrdersMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblOrders);

        jPanel5.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        btnDeleteOrder.setText("حذف الطلب المحدد");
        btnDeleteOrder.addActionListener(this::btnDeleteOrderActionPerformed);
        jPanel6.add(btnDeleteOrder);

        btnRefreshOrders.setText("تحديث سجل الطلبات");
        btnRefreshOrders.addActionListener(this::btnRefreshOrdersActionPerformed);
        jPanel6.add(btnRefreshOrders);

        jPanel5.add(jPanel6, java.awt.BorderLayout.SOUTH);

        jTabbedPane1.addTab("سجل الطلبات المحفوظة", jPanel5);

        getContentPane().add(jTabbedPane1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * دالة حدث النقر على زر "إضافة منتج": تتحقق من صحة المدخلات وعدم تكرار الاسم ثم تضيف المنتج الجديد لقاعدة البيانات.
     */
    private void btnAddProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddProdActionPerformed
        try {
            String name = txtProductName.getText().trim();
            String priceText = txtProductPrice.getText().trim();
            String imagePath = txtImagePath.getText().trim();

            InputValidator.validateProductInput(name, priceText, imagePath);
            double price = Double.parseDouble(priceText);

            // التحقق من عدم تكرار اسم المنتج قبل الإضافة
            if (dbManager.isProductExists(name)) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "يوجد منتج مسجل مسبقاً بنفس الاسم (" + name + ").\nيرجى اختيار اسم آخر أو تعديل المنتج الموجود من الجدول.",
                        "منتج مكرر", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }

            Product newProd = new Product(0, name, price, imagePath);
            dbManager.addProduct(newProd);

            javax.swing.JOptionPane.showMessageDialog(this, "تمت إضافة المنتج بنجاح!", "نجاح", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            loadProductsTable();

        } catch (InvalidInputException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "خطأ في الإدخال", javax.swing.JOptionPane.WARNING_MESSAGE);
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "خطأ في قاعدة البيانات:\n" + ex.getMessage(), "خطأ SQL", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    
    }//GEN-LAST:event_btnAddProdActionPerformed

    /**
     * دالة حدث النقر على صف في جدول المنتجات: تنقل بيانات المنتج المحدد إلى حقول الإدخال لتسهيل تعديله أو حذفه.
     */
    private void tblProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProductsMouseClicked
    int selectedRow = tblProducts.getSelectedRow();
        if (selectedRow != -1) {
            txtProductName.setText(tblProducts.getValueAt(selectedRow, 1).toString());
            txtProductPrice.setText(tblProducts.getValueAt(selectedRow, 2).toString());
            Object imgVal = tblProducts.getValueAt(selectedRow, 3);
            txtImagePath.setText(imgVal != null ? imgVal.toString() : "");
        }
    }//GEN-LAST:event_tblProductsMouseClicked

    /**
     * دالة حدث النقر على زر "تعديل المحدد": تحدث بيانات المنتج المحدد في قاعدة البيانات بعد التحقق من صحة المدخلات.
     */
    private void btnEditProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditProdActionPerformed
int selectedRow = tblProducts.getSelectedRow();
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "يرجى تحديد منتج من الجدول أولاً لتعديله.", "تنبيه", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(tblProducts.getValueAt(selectedRow, 0).toString());
            String name = txtProductName.getText().trim();
            String priceText = txtProductPrice.getText().trim();
            String imagePath = txtImagePath.getText().trim();

            InputValidator.validateProductInput(name, priceText, imagePath);
            double price = Double.parseDouble(priceText);

            Product updatedProd = new Product(id, name, price, imagePath);
            dbManager.updateProduct(updatedProd);

            javax.swing.JOptionPane.showMessageDialog(this, "تم تعديل بيانات المنتج بنجاح!", "نجاح", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            loadProductsTable();

        } catch (InvalidInputException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "خطأ في الإدخال", javax.swing.JOptionPane.WARNING_MESSAGE);
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "خطأ في قاعدة البيانات:\n" + ex.getMessage(), "خطأ SQL", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditProdActionPerformed

    /**
     * دالة حدث النقر على زر "حذف المحدد": تطلب تأكيد المدير ثم تحذف المنتج المحدد نهائياً من قاعدة البيانات.
     */
    private void btnDelProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelProdActionPerformed
        int selectedRow = tblProducts.getSelectedRow();
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "يرجى تحديد منتج من الجدول أولاً لحذفه.", "تنبيه", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "هل أنت متأكد من حذف هذا المنتج نهائياً؟", "تأكيد الحذف", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(tblProducts.getValueAt(selectedRow, 0).toString());
                dbManager.deleteProduct(id);

                javax.swing.JOptionPane.showMessageDialog(this, "تم حذف المنتج بنجاح.");
                clearFields();
                loadProductsTable();
            } catch (java.sql.SQLException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, "خطأ أثناء الحذف:\n" + ex.getMessage(), "خطأ SQL", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDelProdActionPerformed

    /**
     * دالة حدث النقر على زر "مسح الحقول": تستدعي دالة تفريغ الحقول وإلغاء التحديد.
     */
    private void btnClearFieldsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearFieldsActionPerformed
    clearFields();
    }//GEN-LAST:event_btnClearFieldsActionPerformed

    /**
     * دالة حدث النقر على صف في جدول الطلبات.
     */
    private void tblOrdersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblOrdersMouseClicked
  
    }//GEN-LAST:event_tblOrdersMouseClicked

    /**
     * دالة حدث النقر على زر "حذف الطلب المحدد": تطلب تأكيد الحذف ثم تحذف الطلب المختار من قاعدة البيانات وتحدث الجدول.
     */
    private void btnDeleteOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteOrderActionPerformed
int selectedRow = tblOrders.getSelectedRow();
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "يرجى تحديد طلب من الجدول لحذفه.", "تنبيه", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "هل تريد حذف سجل هذا الطلب؟", "تأكيد", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            try {
                int orderId = Integer.parseInt(tblOrders.getValueAt(selectedRow, 0).toString());
                dbManager.deleteOrder(orderId);
                loadOrdersTable();
                javax.swing.JOptionPane.showMessageDialog(this, "تم حذف الطلب.");
            } catch (java.sql.SQLException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, "خطأ أثناء حذف الطلب:\n" + ex.getMessage(), "خطأ SQL", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDeleteOrderActionPerformed

    /**
     * دالة حدث النقر على زر "تحديث سجل الطلبات": تعيد تحميل بيانات الطلبات من قاعدة البيانات.
     */
    private void btnRefreshOrdersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshOrdersActionPerformed
        loadOrdersTable();
    }//GEN-LAST:event_btnRefreshOrdersActionPerformed

    /**
     * دالة حدث النقر على زر "العودة للواجهة الرئيسية": تحدث قائمة المنتجات في المتجر وتعيد عرض الواجهة الرئيسية.
     */
    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
if (mainFrame != null) {
        mainFrame.loadProductsToGUI();
        mainFrame.setVisible(true);
    } else {
        if (dbManager != null) {
            dbManager.close();
        }
        new MainFrame().setVisible(true);
    }
    this.dispose();

    }//GEN-LAST:event_btnBackActionPerformed

    /**
     * @param args the command line arguments
     */
    /**
     * الدالة الرئيسية (main): نقطة تشغيل لوحة إدارة المتجر بشكل مستقل.
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AdminProductsFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClearFields;
    private javax.swing.JButton btnDelProd;
    private javax.swing.JButton btnDeleteOrder;
    private javax.swing.JButton btnEditProd;
    private javax.swing.JButton btnRefreshOrders;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblOrders;
    private javax.swing.JTable tblProducts;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtImagePath;
    private javax.swing.JTextField txtProductName;
    private javax.swing.JTextField txtProductPrice;
    // End of variables declaration//GEN-END:variables
}
