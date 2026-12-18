package apps.collaborators;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsRemoveRequest;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsRemoveResponse;
import java.io.IOException;

public class AppsCollaboratorsRemove {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.collaborators.remove method
        AppsCollaboratorsRemoveRequest request = AppsCollaboratorsRemoveRequest.builder()
                .appId("A0123456789")
                .userId("U0123456789")
                .build();
        AppsCollaboratorsRemoveResponse response = methods.appsCollaboratorsRemove(request);

        // Inspect the response
        System.out.println(response);
    }
}
