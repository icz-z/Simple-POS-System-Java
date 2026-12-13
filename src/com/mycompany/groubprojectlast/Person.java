package com.mycompany.groubprojectlast;

/**
 * الصنف المجرد Person (abstract class)
 * هو الأب العام للأشخاص في النظام. لا يمكن إنشاء كائن منه مباشرة،
 * وإنما نرث منه (مثل Customer).
 */
public abstract class Person {

    // المتغيرات private = مغلفة (encapsulation)
    private String name;
    private String phone;

    // المشيد الافتراضي (default constructor)
    /**
     * المشيد الافتراضي: يهيئ اسم الشخص ورقم جواله بقيم نصية فارغة.
     */
    public Person() {
        this.name = "";
        this.phone = "";
    }

    // المشيد ذو المعاملات (parameterized constructor)
    /**
     * المشيد ذو المعاملات: ينشئ كائناً من الشخص مع التحقق من صحة الاسم ورقم الجوال.
     */
    public Person(String name, String phone) {
        setName(name);
        setPhone(phone);
    }

    // ---------- طرق الاسترجاع (Getters) ----------
    /**
     * دالة استرجاع (Getter): تعيد اسم الشخص.
     */
    public String getName() {
        return name;
    }

    /**
     * دالة استرجاع (Getter): تعيد رقم جوال الشخص.
     */
    public String getPhone() {
        return phone;
    }

    // ---------- طرق التغيير (Setters) مع حماية البيانات ----------
    /**
     * دالة تعيين (Setter): تحفظ اسم الشخص بعد التحقق من أنه غير فارغ وإزالة المسافات الزائدة.
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name.trim();
    }

    /**
     * دالة تعيين (Setter): تحفظ رقم جوال الشخص بعد التحقق من أنه غير فارغ وإزالة المسافات الزائدة.
     */
    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone must not be empty");
        }
        this.phone = phone.trim();
    }

    // طريقة مجردة (abstract method): كل صنف يرث Person لازم يكتب لها تنفيذه الخاص
    /**
     * دالة مجردة (Abstract): تُلزم كل صنف يرث من Person بتنفيذ طريقته الخاصة لعرض معلومات الشخص.
     */
    public abstract String getInfo();
}
