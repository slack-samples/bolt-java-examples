package apps;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.AppsConnectManagerRequest;
import com.slack.api.methods.response.apps.AppsConnectManagerResponse;
import java.io.IOException;

public class AppsConnectManager {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.connectManager method
        AppsConnectManagerRequest request =
                AppsConnectManagerRequest.builder().appId("A0123456789").build();
        AppsConnectManagerResponse response = methods.appsConnectManager(request);

        // Inspect the response
        System.out.println(response);
    }
}
