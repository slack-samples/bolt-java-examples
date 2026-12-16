package apps.collaborators;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsListRequest;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsListResponse;
import java.io.IOException;

public class AppsCollaboratorsList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.collaborators.list method
        AppsCollaboratorsListRequest request =
                AppsCollaboratorsListRequest.builder().appId("A0123456789").build();
        AppsCollaboratorsListResponse response = methods.appsCollaboratorsList(request);

        // Inspect the response
        System.out.println(response);
    }
}
