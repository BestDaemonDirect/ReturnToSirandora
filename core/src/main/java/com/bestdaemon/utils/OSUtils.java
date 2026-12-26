package com.bestdaemon.utils;

public class OSUtils {
    private static String CurrentOS;

    static {
        CurrentOS = System.getProperty("os.name");
        if (CurrentOS == null){
            CurrentOS = "unknown";
        }
        CurrentOS = CurrentOS.toLowerCase();
    }


    private OSUtils(){}


    public static boolean isWindows(){
        return CurrentOS.startsWith("windows");
    }

    public static boolean isMac(){
        return CurrentOS.startsWith("mac");
    }

    public static boolean isIOS() {
        return CurrentOS.startsWith("ios");
    }

    public static boolean isAndroid() {
        String vendor = System.getProperty("java.vendor");
        if (vendor == null) {
            vendor = "unknown";
        }
        vendor = vendor.toLowerCase();

        return vendor.contains("android");
    }

    public static boolean isMobile() {
        return isAndroid() || isIOS();
    }


    public static boolean isDesktop(){
        return !isMobile();
    }

    
}
