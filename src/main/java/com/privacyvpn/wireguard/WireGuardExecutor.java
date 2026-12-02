package com.privacyvpn.wireguard;

import java.io.IOException;

import static com.privacyvpn.system.CommandExecutor.executeCommand;

public class WireGuardExecutor {
    private static final String WG_PATH = WireGuardDetector.getWgExecutablePath().toString();

    public static String getVersion() throws IOException, InterruptedException {
        return executeCommand(WG_PATH, "--version");
    }

    public static String getInterfaces() throws IOException, InterruptedException {
        return executeCommand(WG_PATH, "show", "interfaces");
    }

    public static boolean hasActiveInterfaces() throws IOException, InterruptedException {
        return !getInterfaces().isBlank();
    }
}
