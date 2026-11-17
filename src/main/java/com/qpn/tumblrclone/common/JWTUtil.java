package com.qpn.tumblrclone.common;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JWTUtil {
    @Value("${jwt.secret}")
    private String SECRET;
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 24 giờ

    public String generateToken(Integer userId) throws JOSEException {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + EXPIRATION_TIME);

        // 1. Tạo signer
        JWSSigner signer = new MACSigner(SECRET.getBytes(StandardCharsets.UTF_8));

        // 2.1. Tạo claim
        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(String.valueOf(userId)) // Registered Claim chuẩn của JWT, dùng để định danh chủ thể chính của token
                .claim("userId", userId) // custom claim
                .issueTime(now)
                .expirationTime(expiry)
                .build();
        // 2.2. Tạo header
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS256);
        // 3. Ký
        SignedJWT signedJWT = new SignedJWT(header, claimsSet);
        signedJWT.sign(signer);
        return signedJWT.serialize();
    }
}
