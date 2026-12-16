package bookmarks;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.bookmarks.BookmarksListRequest;
import com.slack.api.methods.response.bookmarks.BookmarksListResponse;
import java.io.IOException;

public class BookmarksList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the bookmarks.list method
        BookmarksListRequest request =
                BookmarksListRequest.builder().channelId("C1RQ000").build();
        BookmarksListResponse response = methods.bookmarksList(request);

        // Inspect the response
        System.out.println(response);
    }
}
