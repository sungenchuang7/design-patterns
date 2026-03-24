package behavioral.chainofresponsibility;

import java.util.Set;

/**
 * CONCRETE HANDLER 1: Authentication
 *
 * Checks if the request has a valid auth token.
 * - If invalid: returns 401 Unauthorized (STOPS the chain)
 * - If valid: passes to the next handler
 */
public class AuthenticationHandler extends Handler {

    // Simulated valid tokens (in reality, validated against a JWT secret or DB)
    private static final Set<String> VALID_TOKENS = Set.of(
            "valid-token-alice",
            "valid-token-bob",
            "admin-super-token");

    // Public paths that don't require authentication
    private static final Set<String> PUBLIC_PATHS = Set.of("/health", "/login", "/public");

    @Override
    public HttpResponse handle(HttpRequest request) {
        System.out.println("  [AuthHandler] Checking auth for: " + request.getPath());

        // Public paths bypass auth
        if (PUBLIC_PATHS.contains(request.getPath())) {
            System.out.println("  [AuthHandler] Public path — skipping auth. ✓");
            return passToNext(request);
        }

        // Check token
        String token = request.getAuthToken();
        if (token == null || !VALID_TOKENS.contains(token)) {
            System.out.println("  [AuthHandler] REJECTED — invalid or missing token. ✗");
            return new HttpResponse(401, "Unauthorized: invalid or missing token", "AuthHandler");
        }

        System.out.println("  [AuthHandler] Token valid. ✓ Passing to next handler.");
        return passToNext(request);
    }
}
