package apps.managed.teamAccess;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.apps.managed.team_access.AppsManagedTeamAccessRevokeRequest;
import com.slack.api.methods.response.apps.managed.team_access.AppsManagedTeamAccessRevokeResponse;
import java.io.IOException;
import java.util.Arrays;

public class AppsManagedTeamAccessRevoke {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the apps.managed.teamAccess.revoke method
        AppsManagedTeamAccessRevokeRequest request = AppsManagedTeamAccessRevokeRequest.builder()
                .appId("A0123456789")
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .build();
        AppsManagedTeamAccessRevokeResponse response = methods.appsManagedTeamAccessRevoke(request);

        // Inspect the response
        System.out.println(response);
    }
}
