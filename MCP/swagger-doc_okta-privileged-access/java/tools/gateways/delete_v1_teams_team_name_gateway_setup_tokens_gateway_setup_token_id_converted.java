/**
 * MCP Server function for Delete a Gateway Setup Token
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

class Delete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getDelete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdHandler(MCPServer.APIConfig config) {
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
        if (args.containsKey("gateway_setup_token_id")) {
            queryParams.add("gateway_setup_token_id=" + args.get("gateway_setup_token_id"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/delete_v1_teams_team_name_gateway_setup_tokens_token_id" + queryString;
                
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
    
    public static MCPServer.Tool createDelete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
        Map<String, Object> team_nameProperty = new HashMap<>();
        team_nameProperty.put("type", "string");
        team_nameProperty.put("required", true);
        team_nameProperty.put("description", "(Required) The name of your Team");
        properties.put("team_name", team_nameProperty);
        Map<String, Object> gateway_setup_token_idProperty = new HashMap<>();
        gateway_setup_token_idProperty.put("type", "string");
        gateway_setup_token_idProperty.put("required", true);
        gateway_setup_token_idProperty.put("description", "(Required) The UUID of a Gateway Setup Token");
        properties.put("gateway_setup_token_id", gateway_setup_token_idProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "delete_v1_teams_team_name_gateway_setup_tokens_token_id",
            "Delete a Gateway Setup Token",
            parameters
        );
        
        return new MCPServer.Tool(definition, getDelete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdHandler(config));
    }
    
}