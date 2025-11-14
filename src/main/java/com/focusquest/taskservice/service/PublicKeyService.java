package com.focusquest.taskservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URL;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Service
public class PublicKeyService {

    private static final String PUBLIC_KEY_URL = "http://localhost:8090/auth/publicKey";
    private static final long CACHE_TTL_MS = 60 * 60 * 1000; // 1 hour

    private PublicKey cachedKey = null;
    private long lastFetchedTime = 0;

    @Autowired
    private RestTemplate restTemplate;
    public synchronized PublicKey getPublicKey() throws Exception {
        long now = System.currentTimeMillis();

        // If key is missing or expired, fetch again
        if (cachedKey == null || now - lastFetchedTime > CACHE_TTL_MS) {
            fetchPublicKey();
        }

        return cachedKey;
    }

    private void fetchPublicKey() throws Exception {
        ResponseEntity<String> response
                = restTemplate.getForEntity(PUBLIC_KEY_URL, String.class);
        String pem = response.getBody();
        pem = pem.replaceAll("-----\\w+ PUBLIC KEY-----", "").replaceAll("\\s", "");

        byte[] decoded = Base64.getDecoder().decode(pem);
        cachedKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decoded));
        lastFetchedTime = System.currentTimeMillis();

        System.out.println("Fetched public key from AuthService");
    }
}