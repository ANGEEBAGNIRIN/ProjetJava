package service;

import model.User;

public class Session {
    private static User currentUser;
    private Session() {} // Singleton

    public static void setUser(User user) { currentUser = user; }
    public static User getUser() { return currentUser; }
    public static boolean isLoggedIn() { return currentUser != null; }
    public static void logout() { currentUser = null; }
    public static void clear() { currentUser = null; }

    public static String getRole() { return currentUser != null ? currentUser.getRole() : null; }
    public static int getUserId() { return currentUser != null ? currentUser.getId() : -1; }
}