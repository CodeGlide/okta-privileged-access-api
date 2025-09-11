/**
 * MCP Server function for List all Clients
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

class Get_V1_Teams_Team_Name_ClientsMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getGet_V1_Teams_Team_Name_ClientsHandler(MCPServer.APIConfig config) {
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
        if (args.containsKey("all")) {
            queryParams.add("all=" + args.get("all"));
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
        if (args.containsKey("state")) {
            queryParams.add("state=" + args.get("state"));
        }
        if (args.containsKey("username")) {
            queryParams.add("username=" + args.get("username"));
        }
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/get_v1_teams_team_name_clients" + queryString;
                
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
    
    public static MCPServer.Tool createGet_V1_Teams_Team_Name_ClientsTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
        Map<String, Object> AcceptProperty = new HashMap<>();
        AcceptProperty.put("type", "string");
        AcceptProperty.put("required", false);
        AcceptProperty.put("description", "");
        properties.put("Accept", AcceptProperty);
        Map<String, Object> allProperty = new HashMap<>();
        allProperty.put("type", "string");
        allProperty.put("required", false);
        allProperty.put("description", "When `true`, returns all Clients for the Team");
        properties.put("all", allProperty);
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
        Map<String, Object> stateProperty = new HashMap<>();
        stateProperty.put("type", "string");
        stateProperty.put("required", false);
        stateProperty.put("description", "Only return Clients with the specified state. Valid statuses: `ACTIVE`, `PENDING`, or `DELETED`.");
        properties.put("state", stateProperty);
        Map<String, Object> usernameProperty = new HashMap<>();
        usernameProperty.put("type", "string");
        usernameProperty.put("required", false);
        usernameProperty.put("description", "Only return Clients assigned to the specified User. An empty string returns unassigned Clients.");
        properties.put("username", usernameProperty);
        Map<String, Object> team_nameProperty = new HashMap<>();
        team_nameProperty.put("type", "string");
        team_nameProperty.put("required", true);
        team_nameProperty.put("description", "(Required) The name of your Team");
        properties.put("team_name", team_nameProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "get_v1_teams_team_name_clients",
            "List all Clients",
            parameters
        );
        
        return new MCPServer.Tool(definition, getGet_V1_Teams_Team_Name_ClientsHandler(config));
    }
    
}