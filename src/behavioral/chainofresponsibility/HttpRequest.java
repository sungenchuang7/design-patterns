package behavioral.chainofresponsibility;

/**
 * Represents an incoming HTTP request traveling through the middleware chain.
 */
public class HttpRequest {

    private final String method;
    private final String path;
    private final String authToken;
    private final String clientIp;
    private final String body;

    public HttpRequest(String method, String path, String authToken, String clientIp, String body) {
        this.method = method;
        this.path = path;
        this.authToken = authToken;
        this.clientIp = clientIp;
        this.body = body;
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getAuthToken() {
        return authToken;
    }

    public String getClientIp() {
        return clientIp;
    }

    public String getBody() {
        return body;
    }

    @Override
    public String toString() {
        return method + " " + path + " (from: " + clientIp + ", auth: "
                + (authToken != null ? authToken.substring(0, Math.min(10, authToken.length())) + "..." : "NONE") + ")";
    }
}
