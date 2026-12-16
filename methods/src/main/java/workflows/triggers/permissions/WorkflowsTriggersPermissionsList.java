package workflows.triggers.permissions;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsListRequest;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsListResponse;
import java.io.IOException;

public class WorkflowsTriggersPermissionsList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the workflows.triggers.permissions.list method
        WorkflowsTriggersPermissionsListRequest request = WorkflowsTriggersPermissionsListRequest.builder()
                .triggerId("Ft0000000001")
                .build();
        WorkflowsTriggersPermissionsListResponse response = methods.workflowsTriggersPermissionsList(request);

        // Inspect the response
        System.out.println(response);
    }
}
