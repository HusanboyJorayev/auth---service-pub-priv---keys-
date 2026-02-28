package org.example.authservice.config;

import org.example.authservice.util.CoreUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.*;

@Configuration
public class RsaKeyConfig {

    @Value("${jwt.private-key}")
    private String privateKeyPath;

    @Value("${jwt.public-key}")
    private String publicKeyPath;

    @Value("${jwt.expiration}")
    private Long keyExpiration;

    public PrivateKey getPrivateKey() throws Exception {
        byte[] keyBytes = Files.readAllBytes(Paths.get("src/main/resources/keys/private.pem"));
        String key = new String(keyBytes)
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");

        PKCS8EncodedKeySpec spec =
                new PKCS8EncodedKeySpec(java.util.Base64.getDecoder().decode(key));

        return KeyFactory.getInstance("RSA").generatePrivate(spec);
    }

    public PublicKey getPublicKey() throws Exception {
        byte[] keyBytes = Files.readAllBytes(Paths.get("src/main/resources/keys/public.pem"));
        String key = new String(keyBytes)
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        X509EncodedKeySpec spec =
                new X509EncodedKeySpec(java.util.Base64.getDecoder().decode(key));

        return KeyFactory.getInstance("RSA").generatePublic(spec);
    }

    public Long getKeyExpiration() {
        return CoreUtils.isPresent(keyExpiration) ? keyExpiration : 360000;
    }
}