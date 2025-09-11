/**
 * MCP Server function for Retrieve a Resource from a Cloud Entitlement Job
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

class Get_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getGet_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisHandler(MCPServer.APIConfig config) {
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
        if (args.containsKey("cloud_entitlement_analysis_id")) {
            queryParams.add("cloud_entitlement_analysis_id=" + args.get("cloud_entitlement_analysis_id"));
        }
        if (args.containsKey("cloud_entitlement_summary_param")) {
            queryParams.add("cloud_entitlement_summary_param=" + args.get("cloud_entitlement_summary_param"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/get_v1_teams_team_name_cloud_entitlement_analyses_analysis" + queryString;
                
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
    
    public static MCPServer.Tool createGet_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(MCPServer.APIConfig config) {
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
        Map<String, Object> cloud_entitlement_analysis_idProperty = new HashMap<>();
        cloud_entitlement_analysis_idProperty.put("type", "string");
        cloud_entitlement_analysis_idProperty.put("required", true);
        cloud_entitlement_analysis_idProperty.put("description", "(Required) The UUID of a Cloud Entitlement Job");
        properties.put("cloud_entitlement_analysis_id", cloud_entitlement_analysis_idProperty);
        Map<String, Object> cloud_entitlement_summary_paramProperty = new HashMap<>();
        cloud_entitlement_summary_paramProperty.put("type", "string");
        cloud_entitlement_summary_paramProperty.put("required", true);
        cloud_entitlement_summary_paramProperty.put("description", "(Required) A specific param within a Cloud Entitlement Job");
        properties.put("cloud_entitlement_summary_param", cloud_entitlement_summary_paramProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "get_v1_teams_team_name_cloud_entitlement_analyses_analysis",
            "Retrieve a Resource from a Cloud Entitlement Job",
            parameters
        );
        
        return new MCPServer.Tool(definition, getGet_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisHandler(config));
    }
    
}