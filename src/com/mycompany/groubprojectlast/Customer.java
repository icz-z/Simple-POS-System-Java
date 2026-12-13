package com.mycompany.groubprojectlast;

/**
 * الصنف Customer يرث من Person (inheritance)
 * يأخذ name و phone من الأب ويضيف customerId.
 */
public class Customer extends Person {

    private int customerId;

    // مشيد افتراضي (default constructor)
    /**
     * مشيد افتراضي: ينشئ كائن عميل بقيم ابتدائية فارغة ورقم عميل يساوي صفراً.
     */
    public Customer() {
        super();
        this.customerId = 0;
    }

    // مشيد بدون رقم: نستخدمه قبل الحفظ، لأن قاعدة البيانات تعطي الرقم تلقائياً
    /**
     * مشيد بدون رقم عميل: يُستخدم عند إنشاء عميل جديد قبل حفظه في قاعدة البيانات حيث يُولّد الرقم تلقائياً.
     */
    public Customer(String name, String phone) {
        super(name, phone);
        this.customerId = 0;
    }

    // مشيد كامل: نستخدمه عند قراءة العميل من قاعدة البيانات
    /**
     * مشيد كامل: يُستخدم عند قراءة بيانات عميل مسجل مسبقاً من قاعدة البيانات بجميع حقوله.
     */
    public Customer(int customerId, String name, String phone) {
        super(name, phone);
        this.customerId = customerId;
    }

    /**
     * دالة استرجاع (Getter): تعيد الرقم التعريفي للعميل.
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * دالة تعيين (Setter): تحدث الرقم التعريفي للعميل.
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    // تنفيذ الطريقة المجردة من Person (overriding)
    @Override
    /**
     * دالة تعيد تنفيذاً مخصصاً لعرض بيانات العميل الكاملة (رقمه، اسمه، ورقم جواله).
     */
    public String getInfo() {
        return "Customer #" + customerId + " - " + getName() + " - " + getPhone();
    }
}
