package elements;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class ListRecordTest {
    @Test
    public void testExample01() {
        RichTextBlock block = ListRecord.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_section",
                  "elements": [
                    {
                      "type": "list_record",
                      "file_id": "F0123456789"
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
        RichTextBlock block = ListRecord.example02();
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
                      "text": "Ron is fixing "
                    },
                    {
                      "type": "list_record",
                      "file_id": "F0123456789",
                      "record_id": "Rec0123456789",
                      "text": "Login times out on mobile",
                      "url": "https://example.slack.com/lists/T0123456789/F0123456789?record_id=Rec0123456789"
                    },
                    {
                      "type": "text",
                      "text": " this sprint."
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
