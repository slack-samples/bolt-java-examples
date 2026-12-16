package elements;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class CitationTest {
    @Test
    public void testExample01() {
        RichTextBlock block = Citation.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_section",
                  "elements": [
                    {
                      "type": "text",
                      "text": "The launch moved to March 4."
                    },
                    {
                      "type": "citation",
                      "url": "https://example.slack.com/docs/T0123456789/F0123456789",
                      "text": "Borant launch plan",
                      "index": 1,
                      "is_slack_url": true,
                      "details": {
                        "citation_type": "file",
                        "descriptor": "Canvas",
                        "file_id": "F0123456789"
                      }
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample02() {
        RichTextBlock block = Citation.example02();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_section",
                  "elements": [
                    {
                      "type": "text",
                      "text": "Borant's support hours are 8 AM to 6 PM Central"
                    },
                    {
                      "type": "citation",
                      "url": "https://example.com/support",
                      "text": "Borant support",
                      "index": 1,
                      "details": {
                        "citation_type": "web",
                        "display_name": "example.com",
                        "title": "Borant support",
                        "snippet": "Our support team is available weekdays from 8 AM to 6 PM Central."
                      }
                    },
                    {
                      "type": "text",
                      "text": ", and weekend coverage starts next month"
                    },
                    {
                      "type": "citation",
                      "url": "https://example.slack.com/archives/C0123456789/p1720710212123456",
                      "text": "Message in #help-desk",
                      "index": 2,
                      "is_slack_url": true,
                      "details": {
                        "citation_type": "message",
                        "channel": "C0123456789",
                        "message_ts": "1720710212.123456"
                      }
                    },
                    {
                      "type": "text",
                      "text": "."
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
