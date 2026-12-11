package bookmarks;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.bookmarks.BookmarksRemoveRequest;
import com.slack.api.methods.response.bookmarks.BookmarksRemoveResponse;
import java.io.IOException;

public class BookmarksRemove {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the bookmarks.remove method
        BookmarksRemoveRequest request = BookmarksRemoveRequest.builder()
                .channelId("C1RQ000")
                .bookmarkId("Bk033XFJ9BTJ")
                .build();
        BookmarksRemoveResponse response = methods.bookmarksRemove(request);

        // Inspect the response
        System.out.println(response);
    }
}
