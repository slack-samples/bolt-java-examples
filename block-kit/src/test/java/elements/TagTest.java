package elements;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class TagTest {
    @Test
    public void testExample01() {
        RichTextBlock block = Tag.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_section",
                  "elements": [
                    {
                      "type": "tag",
                      "text": "In progress"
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
        RichTextBlock block = Tag.example02();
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
                      "text": "Login times out on mobile "
                    },
                    {
                      "type": "tag",
                      "text": "Bug",
                      "color": "red"
                    },
                    {
                      "type": "text",
                      "text": " "
                    },
                    {
                      "type": "tag",
                      "text": "In review",
                      "color": "yellow"
                    },
                    {
                      "type": "text",
                      "text": " "
                    },
                    {
                      "type": "tag",
                      "text": "Mobile",
                      "color": "blue"
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample03() {
        RichTextBlock block = Tag.example03();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_list",
                  "style": "bullet",
                  "elements": [
                    {
                      "type": "rich_text_section",
                      "elements": [
                        {
                          "type": "text",
                          "text": "Billing page redesign "
                        },
                        {
                          "type": "tag",
                          "text": "Shipped",
                          "color": "green"
                        }
                      ]
                    },
                    {
                      "type": "rich_text_section",
                      "elements": [
                        {
                          "type": "text",
                          "text": "Search filters "
                        },
                        {
                          "type": "tag",
                          "text": "In progress",
                          "color": "indigo"
                        }
                      ]
                    },
                    {
                      "type": "rich_text_section",
                      "elements": [
                        {
                          "type": "text",
                          "text": "Dark mode for reports "
                        },
                        {
                          "type": "tag",
                          "text": "Not started",
                          "color": "gray"
                        }
                      ]
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
