package com.privacyvpn.system;

public class SystemInfo {
    public static String getOsName() {
        return System.getProperty("os.name");
    }

    public static String getOsVersion() {
        return System.getProperty("os.version");
    }

    public static String getArchitecture() {
        return System.getProperty("os.arch");
    }

    public static String getJavaVersion() {
        return System.getProperty("java.version");
    }

    public static boolean isWindows() {
        return getOsName().startsWith("Windows");
    }
}