/**
 * MCP Server function for Delete an API key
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

class Delete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getDelete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdHandler(MCPServer.APIConfig config) {
        return (request) -> {
            try {
                Map<String, Object> args = request.getArguments();
                if (args == null) {
                    return new MCPServer.MCPToolResult("Invalid arguments object", true);
                }
                
                List<String> queryParams = new ArrayList<>();
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
        if (args.containsKey("user_name")) {
            queryParams.add("user_name=" + args.get("user_name"));
        }
        if (args.containsKey("key_id")) {
            queryParams.add("key_id=" + args.get("key_id"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/delete_v1_teams_team_name_service_users_user_keys_key_id" + queryString;
                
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
    
    public static MCPServer.Tool createDelete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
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
        Map<String, Object> key_idProperty = new HashMap<>();
        key_idProperty.put("type", "string");
        key_idProperty.put("required", true);
        key_idProperty.put("description", "(Required) The UUID of a Service User key");
        properties.put("key_id", key_idProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "delete_v1_teams_team_name_service_users_user_keys_key_id",
            "Delete an API key",
            parameters
        );
        
        return new MCPServer.Tool(definition, getDelete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdHandler(config));
    }
    
}