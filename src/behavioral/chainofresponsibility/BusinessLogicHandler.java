package behavioral.chainofresponsibility;

/**
 * CONCRETE HANDLER 4: Business Logic
 *
 * The actual request processor — the last in the chain.
 * In a real app, this would call a service layer, database, etc.
 */
public class BusinessLogicHandler extends Handler {

    @Override
    public HttpResponse handle(HttpRequest request) {
        System.out.println("  [BusinessLogic] Processing: " + request.getMethod() + " " + request.getPath());

        // Simulate routing to different endpoints
        String path = request.getPath();
        String method = request.getMethod();

        if (path.startsWith("/api/users") && method.equals("GET")) {
            return new HttpResponse(200, "{\"users\": [\"alice\", \"bob\"]}", "BusinessLogic");
        }
        if (path.startsWith("/api/users") && method.equals("POST")) {
            return new HttpResponse(201, "{\"created\": true, \"id\": 42}", "BusinessLogic");
        }
        if (path.equals("/api/data") && method.equals("GET")) {
            return new HttpResponse(200, "{\"data\": [1, 2, 3]}", "BusinessLogic");
        }

        return new HttpResponse(404, "Route not found: " + method + " " + path, "BusinessLogic");
    }
}
