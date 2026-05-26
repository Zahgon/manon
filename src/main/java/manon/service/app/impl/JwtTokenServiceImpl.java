package manon.service.app.impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;
import manon.app.Cfg;
import manon.service.app.AuthTokenService;
import manon.service.app.JwtTokenService;
import manon.util.Tools;
import org.jetbrains.annotations.NotNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.function.Function;

@Service
@Slf4j
public class JwtTokenServiceImpl implements JwtTokenService {

    private static final String FIELD_TOKEN_ID = "tokenId";

    private final Cfg cfg;

    private final String jwtIssuer;

    private final SecretKey jwtSigningKey;

    private final JwtParser jwtParser;

    private final AuthTokenService authTokenService;

    public JwtTokenServiceImpl(@NotNull Cfg cfg, AuthTokenService authTokenService) {
        this.cfg = cfg;
        this.jwtIssuer = cfg.getSecurityJwtIssuer();
        this.jwtSigningKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(cfg.getSecurityJwtSigningKeyB64()));
        this.jwtParser = Jwts.parser().verifyWith(jwtSigningKey).build();
        this.authTokenService = authTokenService;
    }

    @Override
    public String getUsernameFromToken(String token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getAuthTokenIdFromToken(String token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getClaimFromToken(String token, @NotNull Function<Claims, T> claimsResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Claims getAllClaimsFromToken(String token) {
        return jwtParser.parseSignedClaims(token).getPayload();
    }

    @Override
    public String generateToken(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean validateToken(String token, @NotNull UserDetails userDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
