package bookmarks;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.bookmarks.BookmarksAddRequest;
import com.slack.api.methods.response.bookmarks.BookmarksAddResponse;
import java.io.IOException;

public class BookmarksAdd {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the bookmarks.add method
        BookmarksAddRequest request = BookmarksAddRequest.builder()
                .title("bookmark-example")
                .type("link")
                .channelId("C123TGZ4XYX")
                .link("http://slack.com")
                .build();
        BookmarksAddResponse response = methods.bookmarksAdd(request);

        // Inspect the response
        System.out.println(response);
    }
}
