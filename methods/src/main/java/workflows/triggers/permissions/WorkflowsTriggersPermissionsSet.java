package workflows.triggers.permissions;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetRequest;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetResponse;
import java.io.IOException;
import java.util.Arrays;

public class WorkflowsTriggersPermissionsSet {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the workflows.triggers.permissions.set method
        WorkflowsTriggersPermissionsSetRequest request = WorkflowsTriggersPermissionsSetRequest.builder()
                .triggerId("Ft0000000001")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .build();
        WorkflowsTriggersPermissionsSetResponse response = methods.workflowsTriggersPermissionsSet(request);

        // Inspect the response
        System.out.println(response);
    }
}
