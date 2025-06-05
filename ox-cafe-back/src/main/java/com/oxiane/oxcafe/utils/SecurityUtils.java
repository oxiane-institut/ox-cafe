package com.oxiane.oxcafe.utils;

import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {
    private SecurityUtils() {
    }

    public static String getCurrentUserEmail() {
        return getCurrentUser().getEmail();
    }

    public static String getCurrentUsername() {
        return getCurrentUser().getUsername();
    }

    private static UserDTO getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDTO user) {
            return user;
        }
        throw new IllegalStateException("Aucun utilisateur authentifié");
    }

    public static String getCurrentUserToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object credentials = authentication.getCredentials();
            return credentials != null ? credentials.toString() : null;
        }
        return null;
    }

    /**
     * Vérifie si l'utilisateur courant possède un rôle spécifique.
     */
    public static boolean hasRole(String role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getAuthorities() != null) {
            return authentication.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_" + role.toUpperCase()));
        }
        return false;
    }
}
