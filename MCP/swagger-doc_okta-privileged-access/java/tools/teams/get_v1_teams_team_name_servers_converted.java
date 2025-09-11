/**
 * MCP Server function for List all Servers for a Team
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

class Get_V1_Teams_Team_Name_ServersMCPTool {
    
    public static Function<MCPServer.MCPRequest, MCPServer.MCPToolResult> getGet_V1_Teams_Team_Name_ServersHandler(MCPServer.APIConfig config) {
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
        if (args.containsKey("AdServers")) {
            queryParams.add("AdServers=" + args.get("AdServers"));
        }
        if (args.containsKey("alt_names_contains")) {
            queryParams.add("alt_names_contains=" + args.get("alt_names_contains"));
        }
        if (args.containsKey("bastion")) {
            queryParams.add("bastion=" + args.get("bastion"));
        }
        if (args.containsKey("canonical_name")) {
            queryParams.add("canonical_name=" + args.get("canonical_name"));
        }
        if (args.containsKey("cloud_account")) {
            queryParams.add("cloud_account=" + args.get("cloud_account"));
        }
        if (args.containsKey("cloud_provider")) {
            queryParams.add("cloud_provider=" + args.get("cloud_provider"));
        }
        if (args.containsKey("count")) {
            queryParams.add("count=" + args.get("count"));
        }
        if (args.containsKey("credentialed")) {
            queryParams.add("credentialed=" + args.get("credentialed"));
        }
        if (args.containsKey("descending")) {
            queryParams.add("descending=" + args.get("descending"));
        }
        if (args.containsKey("has_account_under_management")) {
            queryParams.add("has_account_under_management=" + args.get("has_account_under_management"));
        }
        if (args.containsKey("hostname")) {
            queryParams.add("hostname=" + args.get("hostname"));
        }
        if (args.containsKey("id")) {
            queryParams.add("id=" + args.get("id"));
        }
        if (args.containsKey("instance_id")) {
            queryParams.add("instance_id=" + args.get("instance_id"));
        }
        if (args.containsKey("managed")) {
            queryParams.add("managed=" + args.get("managed"));
        }
        if (args.containsKey("offset")) {
            queryParams.add("offset=" + args.get("offset"));
        }
        if (args.containsKey("prev")) {
            queryParams.add("prev=" + args.get("prev"));
        }
        if (args.containsKey("project_name")) {
            queryParams.add("project_name=" + args.get("project_name"));
        }
        if (args.containsKey("state")) {
            queryParams.add("state=" + args.get("state"));
        }
        if (args.containsKey("selector")) {
            queryParams.add("selector=" + args.get("selector"));
        }
        if (args.containsKey("team_name")) {
            queryParams.add("team_name=" + args.get("team_name"));
        }
                
                String queryString = queryParams.isEmpty() ? "" : "?" + String.join("&", queryParams);
                String url = config.getBaseUrl() + "/api/v2/get_v1_teams_team_name_servers" + queryString;
                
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
    
    public static MCPServer.Tool createGet_V1_Teams_Team_Name_ServersTool(MCPServer.APIConfig config) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "object");
        Map<String, Object> properties = new HashMap<>();
        Map<String, Object> AcceptProperty = new HashMap<>();
        AcceptProperty.put("type", "string");
        AcceptProperty.put("required", false);
        AcceptProperty.put("description", "");
        properties.put("Accept", AcceptProperty);
        Map<String, Object> AdServersProperty = new HashMap<>();
        AdServersProperty.put("type", "string");
        AdServersProperty.put("required", false);
        AdServersProperty.put("description", "If `true`, only return AD servers. If `false`, only return Non-AD servers");
        properties.put("AdServers", AdServersProperty);
        Map<String, Object> alt_names_containsProperty = new HashMap<>();
        alt_names_containsProperty.put("type", "string");
        alt_names_containsProperty.put("required", false);
        alt_names_containsProperty.put("description", "Only return Servers that contain the specified alternate name");
        properties.put("alt_names_contains", alt_names_containsProperty);
        Map<String, Object> bastionProperty = new HashMap<>();
        bastionProperty.put("type", "string");
        bastionProperty.put("required", false);
        bastionProperty.put("description", "Only return Servers associated with the specified bastion");
        properties.put("bastion", bastionProperty);
        Map<String, Object> canonical_nameProperty = new HashMap<>();
        canonical_nameProperty.put("type", "string");
        canonical_nameProperty.put("required", false);
        canonical_nameProperty.put("description", "A canonical name");
        properties.put("canonical_name", canonical_nameProperty);
        Map<String, Object> cloud_accountProperty = new HashMap<>();
        cloud_accountProperty.put("type", "string");
        cloud_accountProperty.put("required", false);
        cloud_accountProperty.put("description", "Only return Servers associated with the specified cloud account");
        properties.put("cloud_account", cloud_accountProperty);
        Map<String, Object> cloud_providerProperty = new HashMap<>();
        cloud_providerProperty.put("type", "string");
        cloud_providerProperty.put("required", false);
        cloud_providerProperty.put("description", "Only return Servers associated with the specified cloud provider. Possible values: `aws` or `gce`");
        properties.put("cloud_provider", cloud_providerProperty);
        Map<String, Object> countProperty = new HashMap<>();
        countProperty.put("type", "string");
        countProperty.put("required", false);
        countProperty.put("description", "The number of objects per page");
        properties.put("count", countProperty);
        Map<String, Object> credentialedProperty = new HashMap<>();
        credentialedProperty.put("type", "string");
        credentialedProperty.put("required", false);
        credentialedProperty.put("description", "If `true`, only return unmanaged Servers with credential issuance enabled. If `false`, only return unmanaged Servers with credential issuance disabled.");
        properties.put("credentialed", credentialedProperty);
        Map<String, Object> descendingProperty = new HashMap<>();
        descendingProperty.put("type", "string");
        descendingProperty.put("required", false);
        descendingProperty.put("description", "The object order");
        properties.put("descending", descendingProperty);
        Map<String, Object> has_account_under_managementProperty = new HashMap<>();
        has_account_under_managementProperty.put("type", "string");
        has_account_under_managementProperty.put("required", false);
        has_account_under_managementProperty.put("description", "If `true`, only return Servers that currently have at least one account's password under management'. If `false`, only return servers that do not currently have an account whose password is under management.");
        properties.put("has_account_under_management", has_account_under_managementProperty);
        Map<String, Object> hostnameProperty = new HashMap<>();
        hostnameProperty.put("type", "string");
        hostnameProperty.put("required", false);
        hostnameProperty.put("description", "Only return Servers that contain the specified hostname");
        properties.put("hostname", hostnameProperty);
        Map<String, Object> idProperty = new HashMap<>();
        idProperty.put("type", "string");
        idProperty.put("required", false);
        idProperty.put("description", "Only return Servers with the specified IDs. Only usable for PAM administrative views of servers, not end-user Server views.");
        properties.put("id", idProperty);
        Map<String, Object> instance_idProperty = new HashMap<>();
        instance_idProperty.put("type", "string");
        instance_idProperty.put("required", false);
        instance_idProperty.put("description", "Only return Servers that contain the specified instance ID");
        properties.put("instance_id", instance_idProperty);
        Map<String, Object> managedProperty = new HashMap<>();
        managedProperty.put("type", "string");
        managedProperty.put("required", false);
        managedProperty.put("description", "If `true`, only return managed servers. If `false`, only return unmanaged servers.");
        properties.put("managed", managedProperty);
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
        Map<String, Object> project_nameProperty = new HashMap<>();
        project_nameProperty.put("type", "string");
        project_nameProperty.put("required", false);
        project_nameProperty.put("description", "Only return Servers that belong to the specified Project");
        properties.put("project_name", project_nameProperty);
        Map<String, Object> stateProperty = new HashMap<>();
        stateProperty.put("type", "string");
        stateProperty.put("required", false);
        stateProperty.put("description", "Include Servers with the specified state. Valid statuses: `ACTIVE` or `INACTIVE`.");
        properties.put("state", stateProperty);
        Map<String, Object> selectorProperty = new HashMap<>();
        selectorProperty.put("type", "string");
        selectorProperty.put("required", false);
        selectorProperty.put("description", "Only return Servers that contain the specified Server selectors.");
        properties.put("selector", selectorProperty);
        Map<String, Object> team_nameProperty = new HashMap<>();
        team_nameProperty.put("type", "string");
        team_nameProperty.put("required", true);
        team_nameProperty.put("description", "(Required) The name of your Team");
        properties.put("team_name", team_nameProperty);
        parameters.put("properties", properties);
        
        MCPServer.ToolDefinition definition = new MCPServer.ToolDefinition(
            "get_v1_teams_team_name_servers",
            "List all Servers for a Team",
            parameters
        );
        
        return new MCPServer.Tool(definition, getGet_V1_Teams_Team_Name_ServersHandler(config));
    }
    
}