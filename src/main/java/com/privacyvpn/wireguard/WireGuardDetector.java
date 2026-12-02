package com.privacyvpn.wireguard;

import java.nio.file.Files;
import java.nio.file.Path;

public class WireGuardDetector {
    private static final Path INSTALLATION_PATH = Path.of("C://Program Files//WireGuard");

    public static Path getWgExecutablePath() {
        return INSTALLATION_PATH.resolve("wg.exe");
    }

    public static Path getWireGuardExecutablePath() {
        return INSTALLATION_PATH.resolve("wireguard.exe");
    }

    public static boolean isInstalled() {
        return Files.isRegularFile(getWgExecutablePath()) && Files.isRegularFile(getWireGuardExecutablePath());
    }
}