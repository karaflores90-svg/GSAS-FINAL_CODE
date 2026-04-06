package main;

import admin.adminDashboard;

public class UserSession {

    // private fields
    private static int u_id;
    private static String name;
    private static String email;
    private static String password;
    private static String role;
    private static String status;
    private static String imagePath;

    // Getters
    public static int getUId() {
        return u_id;
    }

    public static String getName() {
        return name;
    }

    public static String getEmail() {
        return email;
    }

    public static String getPassword() {
        return password;
    }

    public static String getRole() {
        return role;
    }

    public static String getStatus() {
        return status;
    }
    
    public static String getImagePath() { // 2. ADDED THIS (Fixes your error)
        return imagePath;
    }

    // Setters
    public static void setUId(int id) {
        u_id = id;
    }

    public static void setName(String n) {
        name = n;
    }

    public static void setEmail(String e) {
        email = e;
    }

    public static void setPassword(String p) {
        password = p;
    }

    public static void setRole(String r) {
        role = r;
    }

    public static void setStatus(String s) {
        status = s;
    }
    public static void setImagePath(String path) { // 3. ADDED THIS
        imagePath = path;
    }

    // Optional: Method to clear session
    public static void clearSession() {
        u_id = 0;
        name = null;
        email = null;
        password = null;
        role = null;
        status = null;
    }
}