package apps;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.AppsDisconnectManagerRequest;
import com.slack.api.methods.response.apps.AppsDisconnectManagerResponse;
import java.io.IOException;

public class AppsDisconnectManager {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.disconnectManager method
        AppsDisconnectManagerRequest request =
                AppsDisconnectManagerRequest.builder().appId("A0123456789").build();
        AppsDisconnectManagerResponse response = methods.appsDisconnectManager(request);

        // Inspect the response
        System.out.println(response);
    }
}
