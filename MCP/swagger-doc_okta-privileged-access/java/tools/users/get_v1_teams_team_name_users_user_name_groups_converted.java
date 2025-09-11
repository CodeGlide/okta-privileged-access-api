/**
 * MCP Server function for List all Groups for a User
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

class Get_V1_Teams_Team_Name_Users_User_GroupsMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getGet_V1_Teams_Team_Name_Users_User_GroupsHandler(MCPServer.APIConfig config) {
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
        if (args.containsKey("id")) {
            queryParams.add("id=" + args.get("id"));
        }
        if (args.containsKey("ignore")) {
            queryParams.add("ignore=" + args.get("ignore"));
        }
        if (args.containsKey("include_deleted")) {
            queryParams.add("include_deleted=" + args.get("include_deleted"));
        }
        if (args.containsKey("offset")) {
            queryParams.add("offset=" + args.get("offset"));
        }
        if (args.containsKey("only_include_deleted")) {
            queryParams.add("only_include_deleted=" + args.get("only_include_deleted"));
        }
        if (args.containsKey("prev")) {
            queryParams.add("prev=" + args.get("prev"));
        }
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
        if (args.containsKey("user_name")) {
            queryParams.add("user_name=" + args.get("user_name"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/get_v1_teams_team_name_users_user_groups" + queryString;
                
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
    
    public static MCPServer.Tool createGet_V1_Teams_Team_Name_Users_User_GroupsTool(MCPServer.APIConfig config) {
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
        Map<String, Object> idProperty = new HashMap<>();
        idProperty.put("type", "string");
        idProperty.put("required", false);
        idProperty.put("description", "Only return results with the specified IDs");
        properties.put("id", idProperty);
        Map<String, Object> ignoreProperty = new HashMap<>();
        ignoreProperty.put("type", "string");
        ignoreProperty.put("required", false);
        ignoreProperty.put("description", "Ignore Groups with the specified names. This is case sensitive.");
        properties.put("ignore", ignoreProperty);
        Map<String, Object> include_deletedProperty = new HashMap<>();
        include_deletedProperty.put("type", "string");
        include_deletedProperty.put("required", false);
        include_deletedProperty.put("description", "If `true`, include deleted Groups in the results");
        properties.put("include_deleted", include_deletedProperty);
        Map<String, Object> offsetProperty = new HashMap<>();
        offsetProperty.put("type", "string");
        offsetProperty.put("required", false);
        offsetProperty.put("description", "The offset value for pagination. The **rel=\"next\"** and **rel=\"prev\"** `Link` headers define the offset for subsequent or previous pages.");
        properties.put("offset", offsetProperty);
        Map<String, Object> only_include_deletedProperty = new HashMap<>();
        only_include_deletedProperty.put("type", "string");
        only_include_deletedProperty.put("required", false);
        only_include_deletedProperty.put("description", "If `true`, only return deleted Groups in the results");
        properties.put("only_include_deleted", only_include_deletedProperty);
        Map<String, Object> prevProperty = new HashMap<>();
        prevProperty.put("type", "string");
        prevProperty.put("required", false);
        prevProperty.put("description", "The direction of paging");
        properties.put("prev", prevProperty);
        Map<String, Object> team_nameProperty = new HashMap<>();
        team_nameProperty.put("type", "string");
        team_nameProperty.put("required", true);
        team_nameProperty.put("description", "(Required) The name of your Team");
        properties.put("team_name", team_nameProperty);
        Map<String, Object> user_nameProperty = new HashMap<>();
        user_nameProperty.put("type", "string");
        user_nameProperty.put("required", true);
        user_nameProperty.put("description", "(Required) The username for an existing User");
        properties.put("user_name", user_nameProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "get_v1_teams_team_name_users_user_groups",
            "List all Groups for a User",
            parameters
        );
        
        return new MCPServer.Tool(definition, getGet_V1_Teams_Team_Name_Users_User_GroupsHandler(config));
    }
    
}