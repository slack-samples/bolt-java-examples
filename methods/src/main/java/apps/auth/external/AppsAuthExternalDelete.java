package apps.auth.external;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.auth.external.AppsAuthExternalDeleteRequest;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalDeleteResponse;
import java.io.IOException;

public class AppsAuthExternalDelete {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.auth.external.delete method
        AppsAuthExternalDeleteRequest request =
                AppsAuthExternalDeleteRequest.builder().appId("A12345").build();
        AppsAuthExternalDeleteResponse response = methods.appsAuthExternalDelete(request);

        // Inspect the response
        System.out.println(response);
    }
}
