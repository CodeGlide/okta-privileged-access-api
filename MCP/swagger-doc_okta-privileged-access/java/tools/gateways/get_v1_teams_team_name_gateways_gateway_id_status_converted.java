/**
 * MCP Server function for Retrieve a status report for a Gateway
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

class Get_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getGet_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusHandler(MCPServer.APIConfig config) {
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
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
        if (args.containsKey("gateway_id")) {
            queryParams.add("gateway_id=" + args.get("gateway_id"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/get_v1_teams_team_name_gateways_gateway_id_status" + queryString;
                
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
    
    public static MCPServer.Tool createGet_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
        Map<String, Object> AcceptProperty = new HashMap<>();
        AcceptProperty.put("type", "string");
        AcceptProperty.put("required", false);
        AcceptProperty.put("description", "");
        properties.put("Accept", AcceptProperty);
        Map<String, Object> team_nameProperty = new HashMap<>();
        team_nameProperty.put("type", "string");
        team_nameProperty.put("required", true);
        team_nameProperty.put("description", "(Required) The name of your Team");
        properties.put("team_name", team_nameProperty);
        Map<String, Object> gateway_idProperty = new HashMap<>();
        gateway_idProperty.put("type", "string");
        gateway_idProperty.put("required", true);
        gateway_idProperty.put("description", "(Required) The UUID of a Gateway");
        properties.put("gateway_id", gateway_idProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "get_v1_teams_team_name_gateways_gateway_id_status",
            "Retrieve a status report for a Gateway",
            parameters
        );
        
        return new MCPServer.Tool(definition, getGet_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusHandler(config));
    }
    
}