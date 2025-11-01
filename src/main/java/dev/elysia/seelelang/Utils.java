package dev.elysia.seelelang;

public class Utils {
    public static boolean isLinux() {
        return System.getProperty("os.name").toLowerCase().contains("nux") || System.getProperty("os.name").toLowerCase().contains("nix");
    }
}
