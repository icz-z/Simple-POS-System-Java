package com.mycompany.groubprojectlast;


import java.util.ArrayList;

/**
 * الصنف Cart: السلة. تجمع المنتجات المختارة وتحسب المجموع الكلي.
 */
public class Cart {

    private ArrayList<Product> items;
    private double totalAmount;

    // المشيد: ينشئ سلة فارغة
    /**
     * المشيد الافتراضي: ينشئ سلة تسوق جديدة فارغة ويهيئ المجموع الكلي بقيمة صفر.
     */
    public Cart() {
        items = new ArrayList<Product>();
        totalAmount = 0.0;
    }

    // إضافة منتج للسلة ثم تحديث المجموع
// إضافة منتج للسلة (ترجع false إذا كان المنتج مضافاً مسبقاً)
    /**
     * دالة تضيف منتجاً جديداً إلى السلة وتعيد حساب المجموع الكلي للسلة.
     */
    public boolean addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }

        items.add(product);
        calculateTotal();
        return true;
    }

    // حذف منتج من السلة حسب مكانه (رقم الصف في الجدول)
    /**
     * دالة تحذف منتجاً من السلة بناءً على موقعه (فهرسه) في القائمة وتحدث المجموع الكلي.
     */
    public void removeProduct(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("Invalid item position");
        }
        items.remove(index);
        calculateTotal();
    }

    // تفريغ السلة بعد إتمام الطلب
    /**
     * دالة تفرغ جميع المنتجات من السلة وتعيد المجموع الكلي إلى الصفر بعد إتمام الطلب.
     */
    public void clear() {
        items.clear();
        totalAmount = 0.0;
    }

    // حساب المجموع الكلي: نجمع أسعار كل المنتجات في السلة
    /**
     * دالة تحسب وتعيد المجموع الكلي لأسعار جميع المنتجات الموجودة حالياً في السلة.
     */
    public double calculateTotal() {
        totalAmount = 0.0;
        for (int i = 0; i < items.size(); i++) {
            totalAmount = totalAmount + items.get(i).getPrice();
        }
        return totalAmount;
    }

    // نرجع نسخة من القائمة حتى لا يعدل أحد السلة من الخارج (حماية البيانات)
    /**
     * دالة تعيد نسخة من قائمة المنتجات الموجودة في السلة لحماية البيانات الأصلية من التعديل المباشر.
     */
    public ArrayList<Product> getItems() {
        return new ArrayList<Product>(items);
    }

    /**
     * دالة استرجاع (Getter): تعيد القيمة الحالية للمجموع الكلي للسلة.
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * دالة تعيد العدد الإجمالي للعناصر المضافة حالياً في السلة.
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * دالة تتحقق مما إذا كانت السلة فارغة (تعيد true إذا لم تحتوي على أي منتجات).
     */
    public boolean isEmpty() {
        if(items.isEmpty())
            return true;
        else{return false;}
        
        }
    }
