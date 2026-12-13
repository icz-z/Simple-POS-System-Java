package com.mycompany.groubprojectlast;

/**
 * الصنف Product: يمثل منتج واحد في النظام.
 */
public class Product {

    private int productId;
    private String productName;
    private double price;
    private String imagePath;

    // مشيد افتراضي (default constructor)
    /**
     * مشيد افتراضي: يهيئ خصائص المنتج بقيم ابتدائية (رقم 0، اسم فارغ، سعر 0.0، ومسار صورة فارغ).
     */
    public Product() {
        this.productId = 0;
        this.productName = "";
        this.price = 0.0;
        this.imagePath = ("");
    }

    // مشيد ذو معاملات (parameterized constructor)
    /**
     * مشيد ذو معاملات: ينشئ كائن منتج ببياناته الكاملة مع التحقق من صحة الاسم والسعر.
     */
    public Product(int productId, String productName, double price, String imagePath) {
        this.productId = productId;
        setProductName(productName);
        setPrice(price);
        this.imagePath = imagePath;
    }

    // ---------- Getters ----------
    /**
     * دالة استرجاع (Getter): تعيد الرقم التعريفي للمنتج.
     */
    public int getProductId() {
        return productId;
    }

    /**
     * دالة استرجاع (Getter): تعيد اسم المنتج.
     */
    public String getProductName() {
        return productName;
    }

    /**
     * دالة استرجاع (Getter): تعيد سعر المنتج.
     */
    public double getPrice() {
        return price;
    }
    /**
     * دالة استرجاع (Getter): تعيد اسم أو مسار ملف صورة المنتج.
     */
    public String getImagePath() { return imagePath;
    }
    // ---------- Setters مع حماية البيانات ----------
    /**
     * دالة تعيين (Setter): تحدث الرقم التعريفي للمنتج.
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }

    /**
     * دالة تعيين (Setter): تحفظ اسم المنتج بعد التحقق من أنه غير فارغ.
     */
    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        this.productName = productName.trim();
    }

    /**
     * دالة تعيين (Setter): تحفظ سعر المنتج بعد التحقق من أنه ليس سالباً.
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.price = price;
    }
    /**
     * دالة تعيين (Setter): تحفظ اسم أو مسار ملف صورة المنتج.
     */
    public void setImagePath(String imagePath) { 
        this.imagePath = imagePath; 
    }

    // يفيد عند عرض المنتج كنص
    @Override
    /**
     * دالة تعيد تمثيلاً نصياً للمنتج يتكون من اسمه وسعره.
     */
    public String toString() {
        return productName + " - " + price;
    }
}
