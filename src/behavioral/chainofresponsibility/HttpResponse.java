package behavioral.chainofresponsibility;

/**
 * Represents the result of processing a request through the chain.
 */
public class HttpResponse {

    private final int statusCode;
    private final String body;
    private final String handledBy;

    public HttpResponse(int statusCode, String body, String handledBy) {
        this.statusCode = statusCode;
        this.body = body;
        this.handledBy = handledBy;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }

    public String getHandledBy() {
        return handledBy;
    }

    public boolean isSuccess() {
        return statusCode >= 200 && statusCode < 300;
    }

    @Override
    public String toString() {
        return "HTTP " + statusCode + " ← " + handledBy + ": " + body;
    }
}
