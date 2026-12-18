package functions.distributions.permissions;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsListRequest;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsListResponse;
import java.io.IOException;

public class FunctionsDistributionsPermissionsList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the functions.distributions.permissions.list method
        FunctionsDistributionsPermissionsListRequest request = FunctionsDistributionsPermissionsListRequest.builder()
                .functionId("Fn12345")
                .build();
        FunctionsDistributionsPermissionsListResponse response = methods.functionsDistributionsPermissionsList(request);

        // Inspect the response
        System.out.println(response);
    }
}
