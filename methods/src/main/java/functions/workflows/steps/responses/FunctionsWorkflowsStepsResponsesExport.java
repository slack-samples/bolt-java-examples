package functions.workflows.steps.responses;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.functions.workflows.steps.responses.FunctionsWorkflowsStepsResponsesExportRequest;
import com.slack.api.methods.response.functions.workflows.steps.responses.FunctionsWorkflowsStepsResponsesExportResponse;
import java.io.IOException;

public class FunctionsWorkflowsStepsResponsesExport {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the functions.workflows.steps.responses.export method
        FunctionsWorkflowsStepsResponsesExportRequest request = FunctionsWorkflowsStepsResponsesExportRequest.builder()
                .stepId("0")
                .workflowId("WfABC123")
                .build();
        FunctionsWorkflowsStepsResponsesExportResponse response =
                methods.functionsWorkflowsStepsResponsesExport(request);

        // Inspect the response
        System.out.println(response);
    }
}
