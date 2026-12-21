package org.assignment_group_1.backend_api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiIntegrationTests {
    @LocalServerPort
    int port;

    private final HttpClient client = HttpClient.newHttpClient();

    private String call(String method, String path, String body, int expected) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path))
                .header("Content-Type", "application/json")
                .method(method, body == null ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(body)).build();
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(expected, response.statusCode(), response.body());
        return response.body();
    }

    private int create(String path, String body) throws Exception {
        String result = call("POST", path, body, 201);
        var matcher = Pattern.compile("\"id\"\\s*:\\s*(\\d+)").matcher(result);
        assertTrue(matcher.find(), result);
        return Integer.parseInt(matcher.group(1));
    }

    @Test
    void crudAndRelationships() throws Exception {
        int user = create("/api/users", """
                {"nickName":"Ada","username":"ada","password":"example"}
                """);
        String userResponse = call("GET", "/api/users/" + user, null, 200);
        assertFalse(userResponse.contains("password"));
        assertTrue(userResponse.contains("\"accountNonExpired\":true"));
        call("PUT", "/api/users/" + user,
                "{\"nickName\":\"Ada L\",\"username\":\"ada\",\"password\":\"updated\"}", 200);
        call("POST", "/api/users", "{\"username\":\"\",\"password\":\"example\"}", 400);
        call("POST", "/api/users", "{\"username\":\"ada\",\"password\":\"example\"}", 409);
        call("GET", "/api/users/999999", null, 404);
        call("GET", "/api/users/page?page=-1&size=10", null, 400);

        int role = create("/api/roles", "{\"name\":\"Editor\"}");
        int permission = create("/api/permissions", "{\"name\":\"Read\"}");
        int assignment = create("/api/role-users",
                "{\"roleId\":" + role + ",\"userId\":" + user + "}");
        int grant = create("/api/role-permissions",
                "{\"roleId\":" + role + ",\"permissionId\":" + permission + "}");
        int menu = create("/api/role-menus", "{\"roleId\":" + role + ",\"menuId\":42}");

        assertTrue(call("GET", "/api/roles/user/" + user, null, 200).contains("Editor"));
        assertTrue(call("GET", "/api/permissions/role/" + role, null, 200).contains("Read"));
        String[] paths = {"users", "roles", "permissions", "role-users", "role-permissions", "role-menus"};
        int[] ids = {user, role, permission, assignment, grant, menu};
        String[] updates = {
            "{\"username\":\"ada\",\"password\":\"example\"}", "{\"name\":\"Editor\"}", "{\"name\":\"Read\"}",
            "{\"roleId\":" + role + ",\"userId\":" + user + "}",
            "{\"roleId\":" + role + ",\"permissionId\":" + permission + "}",
            "{\"roleId\":" + role + ",\"menuId\":43}"
        };
        for (int i = 0; i < paths.length; i++) {
            String path = "/api/" + paths[i];
            call("GET", path, null, 200);
            call("GET", path + "/page?page=0&size=10", null, 200);
            call("GET", path + "/" + ids[i], null, 200);
            call("PUT", path + "/" + ids[i], updates[i], 200);
        }
        for (int i = paths.length - 1; i >= 0; i--) {
            call("DELETE", "/api/" + paths[i] + "/" + ids[i], null, 204);
        }
        call("GET", "/v3/api-docs", null, 200);
        call("GET", "/swagger-ui/index.html", null, 200);
    }
}
