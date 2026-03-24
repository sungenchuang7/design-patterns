package behavioral.chainofresponsibility;

/**
 * CONCRETE HANDLER 3: Logging
 *
 * Always passes to the next handler — this is a "pass-through" handler
 * that adds logging as a side effect. Never stops the chain.
 */
public class LoggingHandler extends Handler {

    private int requestNumber = 0;

    @Override
    public HttpResponse handle(HttpRequest request) {
        requestNumber++;
        System.out.printf("  [LoggingHandler] #%d → %s%n", requestNumber, request);

        HttpResponse response = passToNext(request);

        // Log the response too (after the chain processes it)
        System.out.printf("  [LoggingHandler] #%d ← %s%n", requestNumber, response);
        return response;
    }
}
