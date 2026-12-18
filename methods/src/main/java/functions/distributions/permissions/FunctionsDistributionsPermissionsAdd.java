package functions.distributions.permissions;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsAddRequest;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsAddResponse;
import java.io.IOException;
import java.util.Arrays;

public class FunctionsDistributionsPermissionsAdd {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the functions.distributions.permissions.add method
        FunctionsDistributionsPermissionsAddRequest request = FunctionsDistributionsPermissionsAddRequest.builder()
                .functionId("Fn12345")
                .userIds(Arrays.asList("U1234", "U2345", "U3456"))
                .build();
        FunctionsDistributionsPermissionsAddResponse response = methods.functionsDistributionsPermissionsAdd(request);

        // Inspect the response
        System.out.println(response);
    }
}
