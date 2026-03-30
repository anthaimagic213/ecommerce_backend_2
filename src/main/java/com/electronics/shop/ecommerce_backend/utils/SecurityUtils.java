package com.electronics.shop.ecommerce_backend.utils;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    // Lấy ID (Long) - Dùng để so sánh với seller_id trong DB
    public static Long getCurrentUserId() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof Long) {
            return (Long) principal;
        }
        return null;
    }

    // Nếu bạn vẫn muốn lấy username để chào hỏi chẳng hạn
    // Lưu ý: Nếu ở Filter bạn nhét userId vào principal, thì getName() thường sẽ trả về chuỗi của ID đó.
    public static String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}