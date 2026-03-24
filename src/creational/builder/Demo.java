package creational.builder;

/**
 * BUILDER PATTERN — Demo
 *
 * Building various HTTP requests using the fluent Builder API.
 * Notice how readable and self-documenting the construction is.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        BUILDER PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // 1. Simple GET request — only required fields
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 1. Simple GET Request ──");
        HttpRequest getRequest = new HttpRequest.Builder("GET", "https://api.example.com/users")
                .build();
        System.out.println(getRequest);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 2. Authenticated GET with custom headers and timeout
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 2. Authenticated GET with headers ──");
        HttpRequest authGetRequest = new HttpRequest.Builder("GET", "https://api.example.com/users/42")
                .header("Authorization", "Bearer eyJhbGciOiJSUzI1NiJ9...")
                .header("Accept", "application/json")
                .header("X-Request-ID", "req-abc-123")
                .timeout(10)
                .followRedirects(false)
                .build();
        System.out.println(authGetRequest);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 3. POST request with JSON body
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 3. POST with JSON body ──");
        String jsonBody = """
                {
                  "name": "Alice Smith",
                  "email": "alice@example.com",
                  "role": "admin"
                }
                """;

        HttpRequest postRequest = new HttpRequest.Builder("POST", "https://api.example.com/users")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer token123")
                .body(jsonBody)
                .timeout(15)
                .build();
        System.out.println(postRequest);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 4. Immutability check — you cannot change a built request
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 4. Immutability — headers map is unmodifiable ──");
        try {
            getRequest.getHeaders().put("evil", "injection"); // should throw
        } catch (UnsupportedOperationException e) {
            System.out.println("Caught: Cannot modify headers after build() — object is immutable ✅");
        }

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 5. Validation error
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 5. Validation Error ──");
        try {
            new HttpRequest.Builder("", "https://example.com").build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage() + " ✅");
        }

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 6. POST warning when no body
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 6. POST without body (triggers warning) ──");
        HttpRequest postNoBody = new HttpRequest.Builder("POST", "https://api.example.com/trigger")
                .header("Authorization", "Bearer token")
                .build(); // will warn: POST has no body
        System.out.println(postNoBody);
    }
}
