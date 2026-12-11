package bookmarks;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.bookmarks.BookmarksEditRequest;
import com.slack.api.methods.response.bookmarks.BookmarksEditResponse;
import java.io.IOException;

public class BookmarksEdit {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the bookmarks.edit method
        BookmarksEditRequest request = BookmarksEditRequest.builder()
                .channelId("C1RQ000")
                .bookmarkId("Bk033XFJ9BTJ")
                .title("bookmark-1")
                .link("https://google.com")
                .emoji(":clap:")
                .build();
        BookmarksEditResponse response = methods.bookmarksEdit(request);

        // Inspect the response
        System.out.println(response);
    }
}
