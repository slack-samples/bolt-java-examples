package apps.collaborators;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsAddRequest;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsAddResponse;
import java.io.IOException;

public class AppsCollaboratorsAdd {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.collaborators.add method
        AppsCollaboratorsAddRequest request = AppsCollaboratorsAddRequest.builder()
                .appId("A0123456789")
                .userId("U0123456789")
                .build();
        AppsCollaboratorsAddResponse response = methods.appsCollaboratorsAdd(request);

        // Inspect the response
        System.out.println(response);
    }
}
