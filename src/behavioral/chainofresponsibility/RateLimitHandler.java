package behavioral.chainofresponsibility;

import java.util.HashMap;
import java.util.Map;

/**
 * CONCRETE HANDLER 2: Rate Limiting
 *
 * Limits each IP to 3 requests (in this simple demo).
 * - If over limit: returns 429 Too Many Requests (STOPS the chain)
 * - If within limit: passes to the next handler
 */
public class RateLimitHandler extends Handler {

    private static final int MAX_REQUESTS_PER_IP = 3;
    private final Map<String, Integer> requestCounts = new HashMap<>();

    @Override
    public HttpResponse handle(HttpRequest request) {
        String ip = request.getClientIp();
        int count = requestCounts.merge(ip, 1, Integer::sum); // increment count for this IP
        System.out.println("  [RateLimitHandler] IP " + ip + " has made " + count + " requests.");

        if (count > MAX_REQUESTS_PER_IP) {
            System.out.println("  [RateLimitHandler] RATE LIMITED. ✗");
            return new HttpResponse(429, "Too Many Requests — slow down!", "RateLimitHandler");
        }

        System.out.println("  [RateLimitHandler] Within limit. ✓ Passing to next handler.");
        return passToNext(request);
    }
}
