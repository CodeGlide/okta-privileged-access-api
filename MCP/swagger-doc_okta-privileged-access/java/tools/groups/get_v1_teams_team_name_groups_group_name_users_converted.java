/**
 * MCP Server function for List all Users for a Group
 */

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.function.Function;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

class Get_V1_Teams_Team_Name_Groups_Group_UsersMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getGet_V1_Teams_Team_Name_Groups_Group_UsersHandler(MCPServer.APIConfig config) {
        return (request) -> {
            try {
                Map<String, Object> args = request.getArguments();
                if (args == null) {
                    return new MCPServer.MCPToolResult("Invalid arguments object", true);
                }
                
                List<String> queryParams = new ArrayList<>();
        if (args.containsKey("Accept")) {
            queryParams.add("Accept=" + args.get("Accept"));
        }
        if (args.containsKey("contains")) {
            queryParams.add("contains=" + args.get("contains"));
        }
        if (args.containsKey("count")) {
            queryParams.add("count=" + args.get("count"));
        }
        if (args.containsKey("descending")) {
            queryParams.add("descending=" + args.get("descending"));
        }
        if (args.containsKey("offset")) {
            queryParams.add("offset=" + args.get("offset"));
        }
        if (args.containsKey("prev")) {
            queryParams.add("prev=" + args.get("prev"));
        }
        if (args.containsKey("starts_with")) {
            queryParams.add("starts_with=" + args.get("starts_with"));
        }
        if (args.containsKey("status")) {
            queryParams.add("status=" + args.get("status"));
        }
        if (args.containsKey("user_type")) {
            queryParams.add("user_type=" + args.get("user_type"));
        }
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
        if (args.containsKey("group_name")) {
            queryParams.add("group_name=" + args.get("group_name"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/get_v1_teams_team_name_groups_group_users" + queryString;
                
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + config.getApiKey())
                    .header("Accept", "application/json")
                    .GET()
                    .build();
                
                HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() >= 400) {
                    return new MCPServer.MCPToolResult("API error: " + response.body(), true);
                }
                
                // Pretty print JSON
                ObjectMapper mapper = new ObjectMapper();
                JsonNode jsonNode = mapper.readTree(response.body());
                String prettyJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
                
                return new MCPServer.MCPToolResult(prettyJson);
                
            } catch (IOException | InterruptedException e) {
                return new MCPServer.MCPToolResult("Request failed: " + e.getMessage(), true);
            } catch (Exception e) {
                return new MCPServer.MCPToolResult("Unexpected error: " + e.getMessage(), true);
            }
        };
    }
    
    public static MCPServer.Tool createGet_V1_Teams_Team_Name_Groups_Group_UsersTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
        Map<String, Object> AcceptProperty = new HashMap<>();
        AcceptProperty.put("type", "string");
        AcceptProperty.put("required", false);
        AcceptProperty.put("description", "");
        properties.put("Accept", AcceptProperty);
        Map<String, Object> containsProperty = new HashMap<>();
        containsProperty.put("type", "string");
        containsProperty.put("required", false);
        containsProperty.put("description", "Only return results that include the specified value");
        properties.put("contains", containsProperty);
        Map<String, Object> countProperty = new HashMap<>();
        countProperty.put("type", "string");
        countProperty.put("required", false);
        countProperty.put("description", "The number of objects per page");
        properties.put("count", countProperty);
        Map<String, Object> descendingProperty = new HashMap<>();
        descendingProperty.put("type", "string");
        descendingProperty.put("required", false);
        descendingProperty.put("description", "The object order");
        properties.put("descending", descendingProperty);
        Map<String, Object> offsetProperty = new HashMap<>();
        offsetProperty.put("type", "string");
        offsetProperty.put("required", false);
        offsetProperty.put("description", "The offset value for pagination. The **rel=\"next\"** and **rel=\"prev\"** `Link` headers define the offset for subsequent or previous pages.");
        properties.put("offset", offsetProperty);
        Map<String, Object> prevProperty = new HashMap<>();
        prevProperty.put("type", "string");
        prevProperty.put("required", false);
        prevProperty.put("description", "The direction of paging");
        properties.put("prev", prevProperty);
        Map<String, Object> starts_withProperty = new HashMap<>();
        starts_withProperty.put("type", "string");
        starts_withProperty.put("required", false);
        starts_withProperty.put("description", "Only return Users with a name that begins with the specified value");
        properties.put("starts_with", starts_withProperty);
        Map<String, Object> statusProperty = new HashMap<>();
        statusProperty.put("type", "string");
        statusProperty.put("required", false);
        statusProperty.put("description", "Only return Users with the specified status. Valid statuses: `ACTIVE`, `DISABLED`, and `DELETED`.");
        properties.put("status", statusProperty);
        Map<String, Object> user_typeProperty = new HashMap<>();
        user_typeProperty.put("type", "string");
        user_typeProperty.put("required", false);
        user_typeProperty.put("description", "Only return Users of the specified type. Valid types: `human` and `service`.");
        properties.put("user_type", user_typeProperty);
        Map<String, Object> team_nameProperty = new HashMap<>();
        team_nameProperty.put("type", "string");
        team_nameProperty.put("required", true);
        team_nameProperty.put("description", "(Required) The name of your Team");
        properties.put("team_name", team_nameProperty);
        Map<String, Object> group_nameProperty = new HashMap<>();
        group_nameProperty.put("type", "string");
        group_nameProperty.put("required", true);
        group_nameProperty.put("description", "(Required) The name of a Group");
        properties.put("group_name", group_nameProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "get_v1_teams_team_name_groups_group_users",
            "List all Users for a Group",
            parameters
        );
        
        return new MCPServer.Tool(definition, getGet_V1_Teams_Team_Name_Groups_Group_UsersHandler(config));
    }
    
}