/**
 * Main MCP Server - Handles MCP JSON-RPC protocol
 */

import java.io.*;
import java.util.*;
import java.util.function.Function;
import java.util.concurrent.CompletableFuture;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.ArrayNode;

// Import Get_V1_Teams_Team_Name_Service_UsersMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Service_UsersMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Service_Users_User_KeysMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Service_Users_UserMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Service_Users_User_KeysMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Service_TokenMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Service_Users_UserMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Security_Policy_IdMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Security_PolicyMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Security_Policy_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Security_PolicyMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Security_Policy_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Groups_Group_Attributes_Attribute_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Users_User_Attributes_Attribute_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Attributes_ConflictsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Groups_Group_AttributesMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Users_User_Attributes_Attribute_IdMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Groups_Group_Attributes_Attribute_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Users_User_AttributesMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_All_ServersMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_All_ServerMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_All_Server_AccountsMCPTool - included in same package
// Import Post_V1_ResolveMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Access_ReportsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Access_ReportsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Access_Reports_Report_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Access_Reports_Report_Id_2MCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Gateways_Gateway_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Gateways_Gateway_IdMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Gateways_Gateway_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Gateway_Setup_TokensMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_Id_2MCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_GatewaysMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Gateway_Setup_TokensMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Groups_GroupMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_GroupsMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Groups_Group_UsersMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Groups_Group_Users_UserMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Groups_Group_UsersMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_GroupsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Groups_GroupMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Groups_GroupMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_ClientsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Clients_Client_IdMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Clients_Client_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Clients_Client_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Users_User_GroupsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_UsersMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Current_UserMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Users_UserMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Cloud_Connections_CheckMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Cloud_ConnectionsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Cloud_ConnectionsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_Projects_2MCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_Projects_2MCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_GroupsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Resource_Groups_Group_IdMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resource_GroupsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Resource_Groups_Group_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_IdMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resolve_SecretMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Secret_FoldersMCPTool - included in same package
// Import Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_SecretsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_Vault_Jwks_JsonMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_SettingsMCPTool - included in same package
// Import Put_V1_Teams_Team_Name_SettingsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_ServersMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_StatsMCPTool - included in same package
// Import Get_V1_Teams_Team_Name_RolesMCPTool - included in same package

public class MCPServer {
    
    // Common classes that all tool classes use
    public static class APIConfig {
        private final String baseUrl;
        private final String apiKey;
        
        public APIConfig(String baseUrl, String apiKey) {
            this.baseUrl = baseUrl;
            this.apiKey = apiKey;
        }
        
        public String getBaseUrl() { return baseUrl; }
        public String getApiKey() { return apiKey; }
    }
    
    public static class MCPRequest {
        private Map<String, Object> params;
        
        public Map<String, Object> getParams() { return params; }
        public void setParams(Map<String, Object> params) { this.params = params; }
        
        @SuppressWarnings("unchecked")
        public Map<String, Object> getArguments() {
            if (params != null && params.containsKey("arguments")) {
                return (Map<String, Object>) params.get("arguments");
            }
            return new HashMap<>();
        }
    }
    
    public static class MCPToolResult {
        private final String content;
        private final boolean isError;
        
        public MCPToolResult(String content, boolean isError) {
            this.content = content;
            this.isError = isError;
        }
        
        public MCPToolResult(String content) {
            this(content, false);
        }
        
        public String getContent() { return content; }
        public boolean isError() { return isError; }
    }
    
    public static class ToolDefinition {
        private final String name;
        private final String description;
        private final Map<String, Object> parameters;
        
        public ToolDefinition(String name, String description, Map<String, Object> parameters) {
            this.name = name;
            this.description = description;
            this.parameters = parameters;
        }
        
        public String getName() { return name; }
        public String getDescription() { return description; }
        public Map<String, Object> getParameters() { return parameters; }
    }
    
    public static class Tool {
        private final ToolDefinition definition;
        private final Function<MCPRequest, MCPToolResult> handler;
        
        public Tool(ToolDefinition definition, Function<MCPRequest, MCPToolResult> handler) {
            this.definition = definition;
            this.handler = handler;
        }
        
        public ToolDefinition getDefinition() { return definition; }
        public Function<MCPRequest, MCPToolResult> getHandler() { return handler; }
    }
    
    private static final ObjectMapper mapper = new ObjectMapper();
    private static List<Tool> tools = new ArrayList<>();
    private static APIConfig config;
    
    public static void main(String[] args) {
        try {
            // Initialize configuration
            String baseUrl = System.getenv("API_BASE_URL");
            String apiKey = System.getenv("API_KEY");
            
            if (baseUrl == null || apiKey == null) {
                System.err.println("Error: Please set API_BASE_URL and API_KEY environment variables");
                System.exit(1);
            }
            
            config = new APIConfig(baseUrl, apiKey);
            
            // Register all tools
            tools = Arrays.asList(
            Get_V1_Teams_Team_Name_Service_UsersMCPTool.createGet_V1_Teams_Team_Name_Service_UsersTool(config),
            Post_V1_Teams_Team_Name_Service_UsersMCPTool.createPost_V1_Teams_Team_Name_Service_UsersTool(config),
            Post_V1_Teams_Team_Name_Service_Users_User_KeysMCPTool.createPost_V1_Teams_Team_Name_Service_Users_User_KeysTool(config),
            Put_V1_Teams_Team_Name_Service_Users_UserMCPTool.createPut_V1_Teams_Team_Name_Service_Users_UserTool(config),
            Get_V1_Teams_Team_Name_Service_Users_User_KeysMCPTool.createGet_V1_Teams_Team_Name_Service_Users_User_KeysTool(config),
            Post_V1_Teams_Team_Name_Service_TokenMCPTool.createPost_V1_Teams_Team_Name_Service_TokenTool(config),
            Delete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdMCPTool.createDelete_V1_Teams_Team_Name_Service_Users_User_Keys_Key_IdTool(config),
            Get_V1_Teams_Team_Name_Service_Users_UserMCPTool.createGet_V1_Teams_Team_Name_Service_Users_UserTool(config),
            Delete_V1_Teams_Team_Name_Security_Policy_IdMCPTool.createDelete_V1_Teams_Team_Name_Security_Policy_IdTool(config),
            Post_V1_Teams_Team_Name_Security_PolicyMCPTool.createPost_V1_Teams_Team_Name_Security_PolicyTool(config),
            Put_V1_Teams_Team_Name_Security_Policy_IdMCPTool.createPut_V1_Teams_Team_Name_Security_Policy_IdTool(config),
            Get_V1_Teams_Team_Name_Security_PolicyMCPTool.createGet_V1_Teams_Team_Name_Security_PolicyTool(config),
            Get_V1_Teams_Team_Name_Security_Policy_IdMCPTool.createGet_V1_Teams_Team_Name_Security_Policy_IdTool(config),
            Get_V1_Teams_Team_Name_Groups_Group_Attributes_Attribute_IdMCPTool.createGet_V1_Teams_Team_Name_Groups_Group_Attributes_Attribute_IdTool(config),
            Get_V1_Teams_Team_Name_Users_User_Attributes_Attribute_IdMCPTool.createGet_V1_Teams_Team_Name_Users_User_Attributes_Attribute_IdTool(config),
            Get_V1_Teams_Team_Name_Attributes_ConflictsMCPTool.createGet_V1_Teams_Team_Name_Attributes_ConflictsTool(config),
            Get_V1_Teams_Team_Name_Groups_Group_AttributesMCPTool.createGet_V1_Teams_Team_Name_Groups_Group_AttributesTool(config),
            Put_V1_Teams_Team_Name_Users_User_Attributes_Attribute_IdMCPTool.createPut_V1_Teams_Team_Name_Users_User_Attributes_Attribute_IdTool(config),
            Put_V1_Teams_Team_Name_Groups_Group_Attributes_Attribute_IdMCPTool.createPut_V1_Teams_Team_Name_Groups_Group_Attributes_Attribute_IdTool(config),
            Get_V1_Teams_Team_Name_Users_User_AttributesMCPTool.createGet_V1_Teams_Team_Name_Users_User_AttributesTool(config),
            Get_V1_Teams_Team_Name_All_ServersMCPTool.createGet_V1_Teams_Team_Name_All_ServersTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createDelete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_All_ServerMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_All_ServerTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_All_Server_AccountsMCPTool.createGet_V1_Teams_Team_Name_All_Server_AccountsTool(config),
            Post_V1_ResolveMCPTool.createPost_V1_ResolveTool(config),
            Post_V1_Teams_Team_Name_Access_ReportsMCPTool.createPost_V1_Teams_Team_Name_Access_ReportsTool(config),
            Get_V1_Teams_Team_Name_Access_ReportsMCPTool.createGet_V1_Teams_Team_Name_Access_ReportsTool(config),
            Get_V1_Teams_Team_Name_Access_Reports_Report_IdMCPTool.createGet_V1_Teams_Team_Name_Access_Reports_Report_IdTool(config),
            Get_V1_Teams_Team_Name_Access_Reports_Report_Id_2MCPTool.createGet_V1_Teams_Team_Name_Access_Reports_Report_Id_2Tool(config),
            Put_V1_Teams_Team_Name_Gateways_Gateway_IdMCPTool.createPut_V1_Teams_Team_Name_Gateways_Gateway_IdTool(config),
            Get_V1_Teams_Team_Name_Gateways_Gateway_IdMCPTool.createGet_V1_Teams_Team_Name_Gateways_Gateway_IdTool(config),
            Delete_V1_Teams_Team_Name_Gateways_Gateway_IdMCPTool.createDelete_V1_Teams_Team_Name_Gateways_Gateway_IdTool(config),
            Get_V1_Teams_Team_Name_Gateway_Setup_TokensMCPTool.createGet_V1_Teams_Team_Name_Gateway_Setup_TokensTool(config),
            Get_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusMCPTool.createGet_V1_Teams_Team_Name_Gateways_Gateway_Id_StatusTool(config),
            Get_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_Id_2MCPTool.createGet_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_Id_2Tool(config),
            Get_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdMCPTool.createGet_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdTool(config),
            Get_V1_Teams_Team_Name_GatewaysMCPTool.createGet_V1_Teams_Team_Name_GatewaysTool(config),
            Post_V1_Teams_Team_Name_Gateway_Setup_TokensMCPTool.createPost_V1_Teams_Team_Name_Gateway_Setup_TokensTool(config),
            Delete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdMCPTool.createDelete_V1_Teams_Team_Name_Gateway_Setup_Tokens_Token_IdTool(config),
            Put_V1_Teams_Team_Name_Groups_GroupMCPTool.createPut_V1_Teams_Team_Name_Groups_GroupTool(config),
            Get_V1_Teams_Team_Name_GroupsMCPTool.createGet_V1_Teams_Team_Name_GroupsTool(config),
            Post_V1_Teams_Team_Name_Groups_Group_UsersMCPTool.createPost_V1_Teams_Team_Name_Groups_Group_UsersTool(config),
            Delete_V1_Teams_Team_Name_Groups_Group_Users_UserMCPTool.createDelete_V1_Teams_Team_Name_Groups_Group_Users_UserTool(config),
            Get_V1_Teams_Team_Name_Groups_Group_UsersMCPTool.createGet_V1_Teams_Team_Name_Groups_Group_UsersTool(config),
            Post_V1_Teams_Team_Name_GroupsMCPTool.createPost_V1_Teams_Team_Name_GroupsTool(config),
            Get_V1_Teams_Team_Name_Groups_GroupMCPTool.createGet_V1_Teams_Team_Name_Groups_GroupTool(config),
            Delete_V1_Teams_Team_Name_Groups_GroupMCPTool.createDelete_V1_Teams_Team_Name_Groups_GroupTool(config),
            Get_V1_Teams_Team_Name_ClientsMCPTool.createGet_V1_Teams_Team_Name_ClientsTool(config),
            Put_V1_Teams_Team_Name_Clients_Client_IdMCPTool.createPut_V1_Teams_Team_Name_Clients_Client_IdTool(config),
            Delete_V1_Teams_Team_Name_Clients_Client_IdMCPTool.createDelete_V1_Teams_Team_Name_Clients_Client_IdTool(config),
            Get_V1_Teams_Team_Name_Clients_Client_IdMCPTool.createGet_V1_Teams_Team_Name_Clients_Client_IdTool(config),
            Get_V1_Teams_Team_Name_Users_User_GroupsMCPTool.createGet_V1_Teams_Team_Name_Users_User_GroupsTool(config),
            Get_V1_Teams_Team_Name_UsersMCPTool.createGet_V1_Teams_Team_Name_UsersTool(config),
            Get_V1_Teams_Team_Name_Current_UserMCPTool.createGet_V1_Teams_Team_Name_Current_UserTool(config),
            Get_V1_Teams_Team_Name_Users_UserMCPTool.createGet_V1_Teams_Team_Name_Users_UserTool(config),
            Get_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool.createGet_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(config),
            Get_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool.createGet_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(config),
            Post_V1_Teams_Team_Name_Cloud_Connections_CheckMCPTool.createPost_V1_Teams_Team_Name_Cloud_Connections_CheckTool(config),
            Delete_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesMCPTool.createDelete_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesTool(config),
            Post_V1_Teams_Team_Name_Cloud_ConnectionsMCPTool.createPost_V1_Teams_Team_Name_Cloud_ConnectionsTool(config),
            Get_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesMCPTool.createGet_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesTool(config),
            Post_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesMCPTool.createPost_V1_Teams_Team_Name_Cloud_Entitlement_AnalysesTool(config),
            Put_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool.createPut_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(config),
            Post_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool.createPost_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(config),
            Post_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool.createPost_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(config),
            Post_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisMCPTool.createPost_V1_Teams_Team_Name_Cloud_Entitlement_Analyses_AnalysisTool(config),
            Put_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool.createPut_V1_Teams_Team_Name_Cloud_Connections_Connection_IdTool(config),
            Get_V1_Teams_Team_Name_Cloud_ConnectionsMCPTool.createGet_V1_Teams_Team_Name_Cloud_ConnectionsTool(config),
            Delete_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool.createDelete_V1_Teams_Team_Name_Cloud_Connections_Connection_IdTool(config),
            Get_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool.createGet_V1_Teams_Team_Name_Cloud_Connections_Connection_IdTool(config),
            Get_V1_Teams_Team_Name_Cloud_Connections_Connection_IdMCPTool.createGet_V1_Teams_Team_Name_Cloud_Connections_Connection_IdTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createDelete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_Projects_2MCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_Projects_2Tool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createDelete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_Projects_2MCPTool.createPost_V1_Teams_Team_Name_Resource_Groups_Group_Id_Projects_2Tool(config),
            Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPost_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_GroupsMCPTool.createGet_V1_Teams_Team_Name_Resource_GroupsTool(config),
            Delete_V1_Teams_Team_Name_Resource_Groups_Group_IdMCPTool.createDelete_V1_Teams_Team_Name_Resource_Groups_Group_IdTool(config),
            Post_V1_Teams_Team_Name_Resource_GroupsMCPTool.createPost_V1_Teams_Team_Name_Resource_GroupsTool(config),
            Put_V1_Teams_Team_Name_Resource_Groups_Group_IdMCPTool.createPut_V1_Teams_Team_Name_Resource_Groups_Group_IdTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_IdMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_IdTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createDelete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPost_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPost_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Post_V1_Teams_Team_Name_Resolve_SecretMCPTool.createPost_V1_Teams_Team_Name_Resolve_SecretTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Delete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createDelete_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Secret_FoldersMCPTool.createGet_V1_Teams_Team_Name_Secret_FoldersTool(config),
            Post_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPost_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createGet_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_SecretsMCPTool.createGet_V1_Teams_Team_Name_SecretsTool(config),
            Put_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsMCPTool.createPut_V1_Teams_Team_Name_Resource_Groups_Group_Id_ProjectsTool(config),
            Get_V1_Teams_Team_Name_Vault_Jwks_JsonMCPTool.createGet_V1_Teams_Team_Name_Vault_Jwks_JsonTool(config),
            Get_V1_Teams_Team_Name_SettingsMCPTool.createGet_V1_Teams_Team_Name_SettingsTool(config),
            Put_V1_Teams_Team_Name_SettingsMCPTool.createPut_V1_Teams_Team_Name_SettingsTool(config),
            Get_V1_Teams_Team_Name_ServersMCPTool.createGet_V1_Teams_Team_Name_ServersTool(config),
            Get_V1_Teams_Team_Name_StatsMCPTool.createGet_V1_Teams_Team_Name_StatsTool(config),
            Get_V1_Teams_Team_Name_RolesMCPTool.createGet_V1_Teams_Team_Name_RolesTool(config)
            );
            
            System.err.println("MCP Server started with " + tools.size() + " tools");
            
            // Start JSON-RPC server
            runServer();
            
        } catch (Exception e) {
            System.err.println("Failed to start MCP server: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
    
    private static void runServer() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line;
        
        while ((line = reader.readLine()) != null) {
            JsonNode request = null;
            try {
                request = mapper.readTree(line);
                JsonNode response = handleRequest(request);
                
                if (response != null) {
                    System.out.println(mapper.writeValueAsString(response));
                }
                
            } catch (Exception e) {
                // Send error response
                ObjectNode errorResponse = mapper.createObjectNode();
                errorResponse.put("jsonrpc", "2.0");
                if (request != null && request.has("id")) {
                    errorResponse.put("id", request.get("id").asText());
                } else {
                    errorResponse.putNull("id");
                }
                
                ObjectNode error = mapper.createObjectNode();
                error.put("code", -32603);
                error.put("message", "Internal error: " + e.getMessage());
                errorResponse.set("error", error);
                
                System.out.println(mapper.writeValueAsString(errorResponse));
            }
        }
    }
    
    private static JsonNode handleRequest(JsonNode request) {
        if (!request.has("method")) {
            return createErrorResponse(request, -32600, "Invalid Request");
        }
        
        String method = request.get("method").asText();
        JsonNode params = request.get("params");
        String id = request.has("id") ? request.get("id").asText() : null;
        
        switch (method) {
            case "initialize":
                return handleInitialize(id);
            case "tools/list":
                return handleToolsList(id);
            case "tools/call":
                return handleToolsCall(id, params);
            default:
                return createErrorResponse(request, -32601, "Method not found");
        }
    }
    
    private static JsonNode handleInitialize(String id) {
        ObjectNode response = mapper.createObjectNode();
        response.put("jsonrpc", "2.0");
        response.put("id", id);
        
        ObjectNode result = mapper.createObjectNode();
        result.put("protocolVersion", "2024-11-05");
        
        ObjectNode capabilities = mapper.createObjectNode();
        ObjectNode toolsCapability = mapper.createObjectNode();
        toolsCapability.put("listChanged", false);
        capabilities.set("tools", toolsCapability);
        result.set("capabilities", capabilities);
        
        ObjectNode serverInfo = mapper.createObjectNode();
        serverInfo.put("name", "Opsera MCP Server");
        serverInfo.put("version", "1.0.0");
        result.set("serverInfo", serverInfo);
        
        response.set("result", result);
        return response;
    }
    
    private static JsonNode handleToolsList(String id) {
        ObjectNode response = mapper.createObjectNode();
        response.put("jsonrpc", "2.0");
        response.put("id", id);
        
        ObjectNode result = mapper.createObjectNode();
        ArrayNode toolsArray = mapper.createArrayNode();
        
        for (Tool tool : tools) {
            ObjectNode toolDef = mapper.createObjectNode();
            toolDef.put("name", tool.getDefinition().getName());
            toolDef.put("description", tool.getDefinition().getDescription());
            
            // Convert parameters to JSON
            ObjectNode inputSchema = mapper.valueToTree(tool.getDefinition().getParameters());
            toolDef.set("inputSchema", inputSchema);
            
            toolsArray.add(toolDef);
        }
        
        result.set("tools", toolsArray);
        response.set("result", result);
        return response;
    }
    
    private static JsonNode handleToolsCall(String id, JsonNode params) {
        if (!params.has("name")) {
            return createErrorResponse(null, -32602, "Invalid params: missing 'name'");
        }
        
        String toolName = params.get("name").asText();
        JsonNode arguments = params.has("arguments") ? params.get("arguments") : mapper.createObjectNode();
        
        // Find the tool
        Tool tool = null;
        for (Tool t : tools) {
            if (t.getDefinition().getName().equals(toolName)) {
                tool = t;
                break;
            }
        }
        
        if (tool == null) {
            return createErrorResponse(null, -32602, "Tool not found: " + toolName);
        }
        
        try {
            // Convert arguments to Map
            Map<String, Object> argsMap = mapper.convertValue(arguments, Map.class);
            
            // Create MCP request
            MCPRequest mcpRequest = new MCPRequest();
            Map<String, Object> requestParams = new HashMap<>();
            requestParams.put("arguments", argsMap);
            mcpRequest.setParams(requestParams);
            
            // Execute tool
            MCPToolResult result = tool.getHandler().apply(mcpRequest);
            
            // Create response
            ObjectNode response = mapper.createObjectNode();
            response.put("jsonrpc", "2.0");
            response.put("id", id);
            
            ObjectNode resultObj = mapper.createObjectNode();
            ArrayNode content = mapper.createArrayNode();
            
            ObjectNode textContent = mapper.createObjectNode();
            textContent.put("type", "text");
            textContent.put("text", result.getContent());
            content.add(textContent);
            
            resultObj.set("content", content);
            resultObj.put("isError", result.isError());
            
            response.set("result", resultObj);
            return response;
            
        } catch (Exception e) {
            return createErrorResponse(null, -32603, "Tool execution failed: " + e.getMessage());
        }
    }
    
    private static JsonNode createErrorResponse(JsonNode request, int code, String message) {
        ObjectNode response = mapper.createObjectNode();
        response.put("jsonrpc", "2.0");
        response.put("id", request != null && request.has("id") ? request.get("id").asText() : null);
        
        ObjectNode error = mapper.createObjectNode();
        error.put("code", code);
        error.put("message", message);
        response.set("error", error);
        
        return response;
    }
}