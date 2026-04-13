package org.example;

public class Debugger {
    public static boolean DEBUG = true;
    public static void log(String message) {
        if (DEBUG) {
            System.err.println("[DEBUG] " + message);
        }
    }
}
