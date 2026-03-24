package creational.builder;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * BUILDER PATTERN — HTTP Request
 *
 * HttpRequest is an immutable object. Once built, it cannot be changed.
 * All construction goes through the inner Builder class.
 *
 * Real-world parallel: Java's java.net.http.HttpRequest works exactly this way.
 */
public class HttpRequest {

    // All fields are final — enforces immutability after construction
    private final String method;
    private final String url;
    private final Map<String, String> headers;
    private final String body;
    private final int timeoutSeconds;
    private final boolean followRedirects;

    // Private constructor: ONLY the Builder can create an HttpRequest
    private HttpRequest(Builder builder) {
        this.method = builder.method;
        this.url = builder.url;
        this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(builder.headers));
        this.body = builder.body;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.followRedirects = builder.followRedirects;
    }

    // ── Getters (no setters — immutable!) ──────────────────────────────────

    public String getMethod() {
        return method;
    }

    public String getUrl() {
        return url;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public String getBody() {
        return body;
    }

    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public boolean isFollowRedirects() {
        return followRedirects;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(method).append(" ").append(url).append("\n");
        headers.forEach((k, v) -> sb.append("  ").append(k).append(": ").append(v).append("\n"));
        if (body != null)
            sb.append("  Body: ").append(body).append("\n");
        sb.append("  Timeout: ").append(timeoutSeconds).append("s");
        sb.append(", Follow-Redirects: ").append(followRedirects);
        return sb.toString();
    }

    // ══════════════════════════════════════════════════════════════════════
    // BUILDER (inner class)
    // ══════════════════════════════════════════════════════════════════════

    public static class Builder {

        // Required fields go in the Builder's constructor
        private final String method;
        private final String url;

        // Optional fields with sensible defaults
        private Map<String, String> headers = new LinkedHashMap<>();
        private String body = null;
        private int timeoutSeconds = 30;
        private boolean followRedirects = true;

        /**
         * @param method HTTP method: GET, POST, PUT, DELETE, PATCH, etc.
         * @param url    Full URL including scheme, e.g.,
         *               "https://api.example.com/users"
         */
        public Builder(String method, String url) {
            if (method == null || method.isBlank())
                throw new IllegalArgumentException("method is required");
            if (url == null || url.isBlank())
                throw new IllegalArgumentException("url is required");
            this.method = method.toUpperCase();
            this.url = url;
        }

        /** Add a single HTTP header. Can be called multiple times. */
        public Builder header(String name, String value) {
            if (name == null || name.isBlank())
                throw new IllegalArgumentException("Header name cannot be blank");
            this.headers.put(name, value);
            return this; // return 'this' Builder for chaining
        }

        /** Set the request body. For GET and HEAD requests, this is ignored. */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /** Set the request timeout in seconds. Default is 30. */
        public Builder timeout(int seconds) {
            if (seconds <= 0)
                throw new IllegalArgumentException("Timeout must be positive");
            this.timeoutSeconds = seconds;
            return this;
        }

        /** Whether to automatically follow HTTP redirects. Default is true. */
        public Builder followRedirects(boolean follow) {
            this.followRedirects = follow;
            return this;
        }

        /**
         * Validates all fields and constructs the immutable HttpRequest.
         * This is the terminal method — call it last.
         *
         * @return A fully-constructed, immutable HttpRequest
         * @throws IllegalStateException if the configuration is invalid
         */
        public HttpRequest build() {
            // Validate: POST/PUT/PATCH requests should probably have a body
            if ((method.equals("POST") || method.equals("PUT") || method.equals("PATCH"))
                    && body == null) {
                System.out.println("  [Warning] " + method + " request has no body.");
            }
            return new HttpRequest(this);
        }
    }
}
