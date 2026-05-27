package com.ecomind.common.security.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类
 */
@Slf4j
public class JwtUtil {

    /**
     * 密钥（生产环境应从配置中心读取，长度 >= 256bit）
     */
    private static final String SECRET = "ecomind-ai-jwt-secret-key-2026-secure-token-generation";

    /**
     * Access Token 有效期：2小时
     */
    private static final long ACCESS_EXPIRATION = 7200000L;

    /**
     * Refresh Token 有效期：7天
     */
    private static final long REFRESH_EXPIRATION = 604800000L;

    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成 Access Token
     */
    public static String generateAccessToken(Map<String, Object> claims) {
        return generateToken(claims, ACCESS_EXPIRATION);
    }

    /**
     * 生成 Refresh Token
     */
    public static String generateRefreshToken(Map<String, Object> claims) {
        return generateToken(claims, REFRESH_EXPIRATION);
    }

    private static String generateToken(Map<String, Object> claims, long expiration) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * 解析 Token
     */
    public static Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 验证 Token 是否有效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            log.warn("JWT 验证失败: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 获取用户ID
     */
    public static Long getUserId(String token) {
        Claims claims = parseToken(token);
        return Long.valueOf(claims.getSubject());
    }

    /**
     * 获取租户ID
     */
    public static Long getTenantId(String token) {
        Claims claims = parseToken(token);
        Object tenantId = claims.get("tenant_id");
        return tenantId != null ? Long.valueOf(tenantId.toString()) : null;
    }
}
