/**
 * MCP Server function for Update a Secret Folder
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

class Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsHandler(MCPServer.APIConfig config) {
        return (request) -> {
            try {
                Map<String, Object> args = request.getArguments();
                if (args == null) {
                    return new MCPServer.MCPToolResult("Invalid arguments object", true);
                }
                
                List<String> queryParams = new ArrayList<>();
        if (args.containsKey("Content-Type")) {
            queryParams.add("Content-Type=" + args.get("Content-Type"));
        }
        if (args.containsKey("Accept")) {
            queryParams.add("Accept=" + args.get("Accept"));
        }
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
        if (args.containsKey("resource_group_id")) {
            queryParams.add("resource_group_id=" + args.get("resource_group_id"));
        }
        if (args.containsKey("project_id")) {
            queryParams.add("project_id=" + args.get("project_id"));
        }
        if (args.containsKey("secret_folder_id")) {
            queryParams.add("secret_folder_id=" + args.get("secret_folder_id"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/put_v1_teams_team_name_resource_groups_group_id_projects" + queryString;
                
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
    
    public static MCPServer.Tool createPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
        Map<String, Object> Content-TypeProperty = new HashMap<>();
        Content-TypeProperty.put("type", "string");
        Content-TypeProperty.put("required", false);
        Content-TypeProperty.put("description", "");
        properties.put("Content-Type", Content-TypeProperty);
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
        Map<String, Object> resource_group_idProperty = new HashMap<>();
        resource_group_idProperty.put("type", "string");
        resource_group_idProperty.put("required", true);
        resource_group_idProperty.put("description", "(Required) The UUID of a Resource Group");
        properties.put("resource_group_id", resource_group_idProperty);
        Map<String, Object> project_idProperty = new HashMap<>();
        project_idProperty.put("type", "string");
        project_idProperty.put("required", true);
        project_idProperty.put("description", "(Required) The UUID of a Project");
        properties.put("project_id", project_idProperty);
        Map<String, Object> secret_folder_idProperty = new HashMap<>();
        secret_folder_idProperty.put("type", "string");
        secret_folder_idProperty.put("required", true);
        secret_folder_idProperty.put("description", "(Required) The UUID of a Secret Folder");
        properties.put("secret_folder_id", secret_folder_idProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "put_v1_teams_team_name_resource_groups_group_id_projects",
            "Update a Secret Folder",
            parameters
        );
        
        return new MCPServer.Tool(definition, getPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsHandler(config));
    }
    
}