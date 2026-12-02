package com.privacyvpn.system;

import com.privacyvpn.wireguard.WireGuardKeyGenerator;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class CommandExecutor {
    public static String executeCommand(String... command) throws IOException, InterruptedException {
        return executeCommandWithInput(null, command);
    }

    public static String executeCommandWithInput(
            String input, String... command)
            throws IOException, InterruptedException {

        ProcessBuilder pc = new ProcessBuilder(command);
        pc.redirectErrorStream(true);

        Process process = pc.start();

        try (OutputStream outputStream = process.getOutputStream()) {
            if (input != null) {
                outputStream.write(
                        (input + "\n").getBytes(StandardCharsets.UTF_8)
                );
            }
        }

        byte[] bytes;

        try (InputStream inputStream = process.getInputStream()) {
            bytes = inputStream.readAllBytes();
        }

        String output = new String(bytes, StandardCharsets.UTF_8);

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new IOException(
                    "Command failed with exit code: " + exitCode
                            + "\nDetails: " + output
            );
        }

        return output.strip();
    }
}
