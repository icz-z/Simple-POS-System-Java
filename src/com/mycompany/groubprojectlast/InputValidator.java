package com.mycompany.groubprojectlast;

/**
 * InputValidator class: Validates customer and product input data before saving.
 * Throws InvalidInputException whenever any input fails validation.
 */
public class InputValidator {

    /**
     * Validates that the customer name is not null or empty; otherwise throws InvalidInputException.
     */
    public static void checkName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال اسم العميل");
        }
    }

    /**
     * Validates that the phone number contains digits only, starts with 05, and is 10 digits long.
     */
    public static void checkPhone(String phone) throws InvalidInputException {

        // 1) Field is empty
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidInputException("يرجى إدخال رقم الجوال");
        }
        phone = phone.trim();

        // 2) Non-numeric characters entered
        try {
            Long.parseLong(phone);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("رقم الجوال يجب أن يحتوي على أرقام فقط");
        }

        // 3) Phone number does not start with 05
        if (!phone.startsWith("05")) {
            throw new InvalidInputException("رقم الجوال يجب أن يبدأ بـ 05");
        }

        // 4) Phone number length is not equal to 10 digits
        if (phone.length() != 10) {
            throw new InvalidInputException("رقم الجوال يجب أن يتكون من 10 أرقام");
        }
    }

    /**
     * Validates admin dashboard product inputs (non-empty name, valid positive numeric price,
     * and non-empty image filename).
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
