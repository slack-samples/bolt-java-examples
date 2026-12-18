package functions.distributions.permissions;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsSetRequest;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsSetResponse;
import java.io.IOException;
import java.util.Arrays;

public class FunctionsDistributionsPermissionsSet {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the functions.distributions.permissions.set method
        FunctionsDistributionsPermissionsSetRequest request = FunctionsDistributionsPermissionsSetRequest.builder()
                .functionId("Fn12345")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U1234", "U2345", "U3456"))
                .build();
        FunctionsDistributionsPermissionsSetResponse response = methods.functionsDistributionsPermissionsSet(request);

        // Inspect the response
        System.out.println(response);
    }
}
