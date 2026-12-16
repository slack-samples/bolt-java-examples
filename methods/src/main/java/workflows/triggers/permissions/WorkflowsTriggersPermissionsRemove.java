package workflows.triggers.permissions;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveRequest;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveResponse;
import java.io.IOException;
import java.util.Arrays;

public class WorkflowsTriggersPermissionsRemove {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the workflows.triggers.permissions.remove method
        WorkflowsTriggersPermissionsRemoveRequest request = WorkflowsTriggersPermissionsRemoveRequest.builder()
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .build();
        WorkflowsTriggersPermissionsRemoveResponse response = methods.workflowsTriggersPermissionsRemove(request);

        // Inspect the response
        System.out.println(response);
    }
}
