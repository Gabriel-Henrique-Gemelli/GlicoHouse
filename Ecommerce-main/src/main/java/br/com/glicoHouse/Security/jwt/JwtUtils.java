package br.com.glicoHouse.Security.jwt;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtUtils {

	public static final String JWT_BEARER = "Bearer ";
	public static final String JWT_AUTHORIZATION = "Authorization";
	public static final String SECRET_KEY = java.util.Objects.requireNonNull(System.getenv("JWT_SECRET"), "JWT_SECRET environment variable is required");
	public static final long EXPIRE_DAYS = 0;
	public static final long EXPIRE_HOURS = 0;
	public static final long EXPIRE_MINUTES = 30;

	private JwtUtils() {
	}

	private static SecretKey generateKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
	}

	private static Date toExpireDate(Date start) {
		LocalDateTime dateTime = start.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		LocalDateTime end = dateTime.plusDays(EXPIRE_DAYS).plusHours(EXPIRE_HOURS).plusMinutes(EXPIRE_MINUTES);
		return Date.from(end.atZone(ZoneId.systemDefault()).toInstant());
	}

	public static JwtToken createToken(Long id, String username, String role) {
		Date issuedAt = new Date();
		Date limit = toExpireDate(issuedAt);
		String token = Jwts.builder().header().add("typ", "JWT").and().subject(username).claim("Id", id)
				.issuedAt(issuedAt).expiration(limit).signWith(generateKey()).claim("role", role).compact();
		return new JwtToken(token);

	}

	private static Claims getClaimsFromToken(String token) {
		try {
			return Jwts.parser().verifyWith(generateKey()).build().parseSignedClaims(refactorToken(token)).getPayload();
		} catch (JwtException ex) {
			log.error(String.format("Token invalido %s", ex.getMessage()));
		}
		return null;
	}

	public static Long getUserIdFromToken(String token) {
		Claims claims = getClaimsFromToken(token);
		if (claims != null && claims.get("Id") != null) {
			return claims.get("Id", Long.class);
		}
		return null;
	}

	public static String getNomeFromToken(String token) {
		return getClaimsFromToken(token).getSubject();
	}

	public static boolean isTokenValid(String token) {
		try {
			Jwts.parser().verifyWith(generateKey()).build().parseSignedClaims(refactorToken(token));
			return true;
		} catch (ExpiredJwtException ex) {
			log.error(String.format("Token invalido %s", ex.getMessage()));
		} catch (JwtException ex) {
			log.error(String.format("Token invalido %s", ex.getMessage()));
		}

		return false;
	}

	private static String refactorToken(String token) {
		if (token.startsWith(JWT_BEARER)) {
			return token.substring(JWT_BEARER.length());
		}
		return token;
	}
}
