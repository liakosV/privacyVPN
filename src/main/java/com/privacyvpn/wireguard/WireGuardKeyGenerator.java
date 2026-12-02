package com.privacyvpn.wireguard;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import static com.privacyvpn.system.CommandExecutor.executeCommand;
import static com.privacyvpn.system.CommandExecutor.executeCommandWithInput;


public class WireGuardKeyGenerator {
    private static final String WG_PATH = WireGuardDetector.getWgExecutablePath().toString();

    public static String generatePrivateKey() throws IOException, InterruptedException {
        return executeCommand(WG_PATH, "genkey");
    }

    public static String generatePublicKey(String privateKey) throws IOException, InterruptedException {
        return executeCommandWithInput(privateKey, WG_PATH, "pubkey");
    }
}
