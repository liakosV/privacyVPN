package com.privacyvpn;


import com.privacyvpn.system.SystemInfo;
import com.privacyvpn.wireguard.WireGuardDetector;
import com.privacyvpn.wireguard.WireGuardExecutor;
import com.privacyvpn.wireguard.WireGuardKeyGenerator;

import java.io.IOException;

public class App
{
    public static void main( String[] args ) throws IOException, InterruptedException {
        System.out.println(
            SystemInfo.getOsName() +
            SystemInfo.getArchitecture() +
            SystemInfo.getJavaVersion() +
            SystemInfo.isWindows()
        );

        System.out.println(WireGuardDetector.getWgExecutablePath() + "\n" + WireGuardDetector.getWireGuardExecutablePath());
        System.out.println(WireGuardDetector.isInstalled());

        ProcessBuilder processBuilder = new ProcessBuilder("whoami");
        processBuilder.inheritIO();
        Process process = processBuilder.start();

        String version = WireGuardExecutor.getVersion();
        System.out.println(version);

        String interfaces = WireGuardExecutor.getInterfaces();
        System.out.println(interfaces);

        String privateKey = WireGuardKeyGenerator.generatePrivateKey();

        System.out.println("Private key generated: "
                + !privateKey.isBlank());

        System.out.println("Key length: "
                + privateKey.length());

        String publicKey = WireGuardKeyGenerator.generatePublicKey(privateKey);

        System.out.println("Public key generated: " + !publicKey.isBlank());
        System.out.println("Public key length: " + publicKey.length());

        System.out.println("Keys are different: " + !privateKey.equals(publicKey));
    }
}
