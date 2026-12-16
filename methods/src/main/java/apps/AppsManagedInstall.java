package apps;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.AppsManagedInstallRequest;
import com.slack.api.methods.response.apps.AppsManagedInstallResponse;
import java.io.IOException;
import java.util.Arrays;

public class AppsManagedInstall {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.managedInstall method
        AppsManagedInstallRequest request = AppsManagedInstallRequest.builder()
                .appId("A0123456789")
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .build();
        AppsManagedInstallResponse response = methods.appsManagedInstall(request);

        // Inspect the response
        System.out.println(response);
    }
}
