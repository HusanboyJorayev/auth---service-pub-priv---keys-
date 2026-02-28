package org.example.authservice.config;

import java.io.FileWriter;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class KeyGeneratorUtil {

    public static void main(String[] args) throws Exception {

        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        KeyPair keyPair = generator.generateKeyPair();

        String privateKey = Base64.getEncoder().encodeToString(
                keyPair.getPrivate().getEncoded());

        String publicKey = Base64.getEncoder().encodeToString(
                keyPair.getPublic().getEncoded());

        try (FileWriter fw = new FileWriter("private.pem")) {
            fw.write("-----BEGIN PRIVATE KEY-----\n");
            fw.write(privateKey);
            fw.write("\n-----END PRIVATE KEY-----");
        }

        try (FileWriter fw = new FileWriter("public.pem")) {
            fw.write("-----BEGIN PUBLIC KEY-----\n");
            fw.write(publicKey);
            fw.write("\n-----END PUBLIC KEY-----");
        }

        System.out.println("Keys generated successfully");
    }
}