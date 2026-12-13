package com.mycompany.groubprojectlast;

/**
 * الصنف InvalidInputException: صنف استثناء خاص بالمشروع (custom exception).
 * نلقيه (throw) عندما يدخل المستخدم بيانات غير صحيحة،
 * مثل ترك اسم العميل فارغاً أو رقم جوال لا يبدأ بـ 05.
 * يرث من الصنف Exception لذلك هو من نوع checked exception.
 */
public class InvalidInputException extends Exception {

    // مشيد افتراضي: يمرر رسالة خطأ عامة للصنف الأب
    /**
     * مشيد افتراضي: يمرر رسالة خطأ عامة للصنف الأب عند إدخال بيانات غير صالحة.
     */
    public InvalidInputException() {
        super("البيانات المدخلة غير صحيحة");
    }

    // مشيد يستقبل رسالة الخطأ ويمررها للصنف الأب
    /**
     * مشيد ذو معامل: يستقبل رسالة الخطأ المخصصة ويمررها للصنف الأب لعرضها للمستخدم.
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
