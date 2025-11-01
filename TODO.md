# TODO: Comprehensive Project Enhancement - Security Improvements

## Completed: Fix JWT Auth and Security Enhancements

### Completed Steps:
- [x] Update JwtUtil.java: Change access token expiry to 15 minutes, add iss, aud claims, validate alg, iss, aud, expiry, signature.
- [x] Update application.properties: Add jwt.access.expiration=900000 (15 min), jwt.refresh.expiration=2592000000 (30 days), jwt.issuer, jwt.audience.
- [x] Update AuthService.java: Add logoutAllSessions method to revoke all refresh tokens for user.
- [x] Update AuthController.java: Add /logout endpoint to call logoutAllSessions, clear cookie.
- [x] Update SecurityConfig.java: Add rate limiting to auth routes (e.g., 10 requests/min), secure headers (HSTS, CSP, etc.), CORS per environment (dev/prod).
- [x] Update GlobalExceptionHandler.java: Ensure consistent error responses.
- [x] Update DTOs: Add @Valid and validation annotations for input sanitization.
- [x] Update application-prod.properties: Configure HTTPS (server.ssl.*).

### Remaining Optional Tasks:
- [ ] Test auth flow: login, refresh, logout.
- [ ] Add unit tests for AuthService.
- [ ] Update frontend to handle short-lived tokens and auto-refresh.
