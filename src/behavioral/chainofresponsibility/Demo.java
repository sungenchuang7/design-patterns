package behavioral.chainofresponsibility;

/**
 * CHAIN OF RESPONSIBILITY PATTERN — Demo
 *
 * Builds a middleware pipeline and sends various requests through it.
 * Each request travels through Auth → RateLimit → Logging → BusinessLogic.
 *
 * The chain:
 *
 * Request
 * ↓
 * AuthenticationHandler ─── (invalid token) ──→ 401 Unauthorized
 * ↓ (valid)
 * RateLimitHandler ─── (over limit) ────→ 429 Too Many Requests
 * ↓ (within limit)
 * LoggingHandler ─── (always passes) ──→ logs request+response
 * ↓
 * BusinessLogicHandler ────────────────────→ 200 OK / 201 Created
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║    CHAIN OF RESPONSIBILITY PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Build the chain — each handler's setNext() returns the next,
        // allowing fluent left-to-right chaining
        // ─────────────────────────────────────────────────────────────────
        Handler authHandler = new AuthenticationHandler();
        authHandler
                .setNext(new RateLimitHandler())
                .setNext(new LoggingHandler())
                .setNext(new BusinessLogicHandler());

        System.out.println("Chain: Auth → RateLimit → Logging → BusinessLogic\n");

        // ─────────────────────────────────────────────────────────────────
        // Request 1: Valid authenticated request
        // ─────────────────────────────────────────────────────────────────
        System.out.println("═══ Request 1: Valid GET /api/users ═══");
        HttpRequest req1 = new HttpRequest("GET", "/api/users", "valid-token-alice", "192.168.1.1", null);
        HttpResponse res1 = authHandler.handle(req1);
        System.out.println("  FINAL RESPONSE: " + res1 + "\n");

        // ─────────────────────────────────────────────────────────────────
        // Request 2: Missing auth token — stopped at AuthHandler
        // ─────────────────────────────────────────────────────────────────
        System.out.println("═══ Request 2: No auth token ═══");
        HttpRequest req2 = new HttpRequest("GET", "/api/users", null, "10.0.0.5", null);
        HttpResponse res2 = authHandler.handle(req2);
        System.out.println("  FINAL RESPONSE: " + res2 + "\n");

        // ─────────────────────────────────────────────────────────────────
        // Request 3: Public path — auth skipped, goes through full chain
        // ─────────────────────────────────────────────────────────────────
        System.out.println("═══ Request 3: Public /health endpoint ═══");
        HttpRequest req3 = new HttpRequest("GET", "/health", null, "172.16.0.1", null);
        HttpResponse res3 = authHandler.handle(req3);
        System.out.println("  FINAL RESPONSE: " + res3 + "\n");

        // ─────────────────────────────────────────────────────────────────
        // Request 4-5: Rate limit exceeded for IP 192.168.1.1
        // (already made 1 request above, limit is 3)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("═══ Request 4: Second request from same IP ═══");
        HttpRequest req4 = new HttpRequest("GET", "/api/data", "valid-token-alice", "192.168.1.1", null);
        HttpResponse res4 = authHandler.handle(req4);
        System.out.println("  FINAL RESPONSE: " + res4 + "\n");

        System.out.println("═══ Request 5: Third request — at limit ═══");
        HttpRequest req5 = new HttpRequest("POST", "/api/users", "valid-token-bob", "192.168.1.1",
                "{\"name\":\"Charlie\"}");
        HttpResponse res5 = authHandler.handle(req5);
        System.out.println("  FINAL RESPONSE: " + res5 + "\n");

        System.out.println("═══ Request 6: Fourth request — RATE LIMITED ═══");
        HttpRequest req6 = new HttpRequest("GET", "/api/users", "admin-super-token", "192.168.1.1", null);
        HttpResponse res6 = authHandler.handle(req6);
        System.out.println("  FINAL RESPONSE: " + res6 + "\n");

        System.out.println("Adding a new handler (e.g., InputValidation) = just insert in chain.");
        System.out.println("No existing handler needs to change. ✅");
    }
}
