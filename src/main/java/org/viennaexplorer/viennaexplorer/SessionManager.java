package org.viennaexplorer.viennaexplorer;

public final class SessionManager {

    private static AccessMode currentMode = AccessMode.GUEST;

    private SessionManager() {
    }

    public static AccessMode getCurrentMode() {
        return currentMode;
    }

    public static boolean isAdmin() {
        return currentMode == AccessMode.ADMIN;
    }

    public static boolean login(String username, String password) {
        String adminUser = System.getenv("ADMIN");
        String adminPassword = System.getenv("ADMIN_PASSWORD");

        if (adminUser == null || adminUser.isBlank()
                || adminPassword == null || adminPassword.isBlank()) {
            return false;
        }

        if (adminUser.equals(username) && adminPassword.equals(password)) {
            currentMode = AccessMode.ADMIN;
            return true;
        }

        return false;
    }

    public static void logout() {
        currentMode = AccessMode.GUEST;
    }
}