package apps.auth.external;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.auth.external.AppsAuthExternalGetRequest;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalGetResponse;
import java.io.IOException;

public class AppsAuthExternalGet {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.auth.external.get method
        AppsAuthExternalGetRequest request = AppsAuthExternalGetRequest.builder()
                .externalTokenId("Et12345ABCDE")
                .forceRefresh(true)
                .build();
        AppsAuthExternalGetResponse response = methods.appsAuthExternalGet(request);

        // Inspect the response
        System.out.println(response);
    }
}
