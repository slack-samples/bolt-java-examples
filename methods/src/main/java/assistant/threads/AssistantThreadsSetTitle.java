package assistant.threads;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.assistant.threads.AssistantThreadsSetTitleRequest;
import com.slack.api.methods.response.asssistant.threads.AssistantThreadsSetTitleResponse;
import java.io.IOException;

public class AssistantThreadsSetTitle {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the assistant.threads.setTitle method
        AssistantThreadsSetTitleRequest request = AssistantThreadsSetTitleRequest.builder()
                .title("Holidays this year")
                .channelId("D324567865")
                .threadTs("1786543.345678")
                .build();
        AssistantThreadsSetTitleResponse response = methods.assistantThreadsSetTitle(request);

        // Inspect the response
        System.out.println(response);
    }
}
