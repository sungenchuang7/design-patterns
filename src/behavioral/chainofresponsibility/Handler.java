package behavioral.chainofresponsibility;

/**
 * HANDLER INTERFACE
 *
 * Each handler in the chain either:
 * (a) Handles the request and returns a response (stopping the chain), OR
 * (b) Passes the request to the next handler (continue the chain)
 *
 * UML:
 *
 * «abstract»
 * Handler
 * ─────────────────────────────────────
 * - next: Handler
 * + setNext(handler): Handler
 * + handle(request): HttpResponse
 * # passToNext(request): HttpResponse ← calls next.handle()
 * △
 * ├── AuthenticationHandler
 * ├── RateLimitHandler
 * ├── LoggingHandler
 * └── BusinessLogicHandler
 *
 * The chain:
 * Auth → RateLimit → Logging → BusinessLogic → null (end of chain)
 *
 * Real-world equivalents:
 * - Java Servlet Filters
 * - Spring Security filter chain
 * - Node.js Express middleware (req, res, next)
 * - AWS API Gateway request/response interceptors
 */
public abstract class Handler {

    private Handler next; // the next handler in the chain

    /**
     * Set the next handler — returns it for fluent chaining:
     * a.setNext(b).setNext(c)
     */
    public Handler setNext(Handler next) {
        this.next = next;
        return next; // return next so we can chain: auth.setNext(rateLimit).setNext(logger)
    }

    /** Process the request. Subclasses implement this. */
    public abstract HttpResponse handle(HttpRequest request);

    /** Pass the request to the next handler in the chain (if there is one). */
    protected HttpResponse passToNext(HttpRequest request) {
        if (next == null) {
            // End of chain and nobody handled it — return a default response
            return new HttpResponse(404, "No handler found for: " + request.getPath(), "Default");
        }
        return next.handle(request);
    }
}
