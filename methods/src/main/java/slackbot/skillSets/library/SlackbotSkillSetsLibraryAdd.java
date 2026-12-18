package slackbot.skillSets.library;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.library.SlackbotSkillSetsLibraryAddRequest;
import com.slack.api.methods.response.slackbot.skill_sets.library.SlackbotSkillSetsLibraryAddResponse;
import java.io.IOException;

public class SlackbotSkillSetsLibraryAdd {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.library.add method
        SlackbotSkillSetsLibraryAddRequest request = SlackbotSkillSetsLibraryAddRequest.builder()
                .skillSetId("F0789IJKL")
                .build();
        SlackbotSkillSetsLibraryAddResponse response = methods.slackbotSkillSetsLibraryAdd(request);

        // Inspect the response
        System.out.println(response);
    }
}
