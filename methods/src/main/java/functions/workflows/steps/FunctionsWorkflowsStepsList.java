package functions.workflows.steps;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.functions.workflows.steps.FunctionsWorkflowsStepsListRequest;
import com.slack.api.methods.response.functions.workflows.steps.FunctionsWorkflowsStepsListResponse;
import java.io.IOException;

public class FunctionsWorkflowsStepsList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the functions.workflows.steps.list method
        FunctionsWorkflowsStepsListRequest request = FunctionsWorkflowsStepsListRequest.builder()
                .functionId("Fn010N")
                .workflowId("WfABC123")
                .build();
        FunctionsWorkflowsStepsListResponse response = methods.functionsWorkflowsStepsList(request);

        // Inspect the response
        System.out.println(response);
    }
}
