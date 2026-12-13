package com.mycompany.groubprojectlast;

/**
 * الصنف InputValidator: يتحقق من بيانات العميل والمنتجات قبل حفظها.
 * إذا كانت البيانات غير صحيحة يلقي استثناء InvalidInputException.
 */
public class InputValidator {

    // التحقق من اسم العميل: لا يكون فارغاً
    /**
     * دالة تتحقق من صحة اسم العميل وتضمن أنه غير فارغ، وإلا تلقي استثناء InvalidInputException.
     */
    public static void checkName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال اسم العميل");
        }
    }

    // التحقق من رقم الجوال: أرقام فقط، يبدأ بـ 05، ويتكون من 10 أرقام
    /**
     * دالة تتحقق من صحة رقم الجوال بحيث يكون أرقاماً فقط، يبدأ بـ 05، ويتكون من 10 خانات.
     */
    public static void checkPhone(String phone) throws InvalidInputException {

        // 1) الحقل فارغ
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال رقم الجوال");
        }
        phone = phone.trim();

        // 2) إدخال نص بدل الأرقام
        try {
            Long.parseLong(phone);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("رقم الجوال يجب أن يحتوي على أرقام فقط");
        }

        // 3) رقم الجوال لا يبدأ بـ 05
        if (!phone.startsWith("05")) {
            throw new InvalidInputException("رقم الجوال يجب أن يبدأ بـ 05");
        }

        // 4) عدد الأرقام لا يساوي 10
        if (phone.length() != 10) {
            throw new InvalidInputException("رقم الجوال يجب أن يتكون من 10 أرقام");
        }
    }

    // التحقق من بيانات المنتج في لوحة الإدارة (الاسم، السعر، اسم ملف الصورة)
    /**
     * دالة تتحقق من صحة مدخلات المنتج في لوحة الإدارة (الاسم غير فارغ، السعر رقمي وأكبر من صفر، واسم الصورة غير فارغ).
     */
    public static void validateProductInput(String name, String priceText, String imagePath) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال اسم المنتج");
        }
        if (priceText == null || priceText.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال سعر المنتج");
        }
        try {
            double price = Double.parseDouble(priceText.trim());
            if (price <= 0) {
                throw new InvalidInputException("السعر يجب أن يكون أكبر من صفر");
            }
        } catch (NumberFormatException e) {
            throw new InvalidInputException("يرجى إدخال رقم صحيح في خانة السعر");
        }
        if (imagePath == null || imagePath.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال اسم ملف الصورة (مثال: pen.jpeg)");
        }
    }
}
