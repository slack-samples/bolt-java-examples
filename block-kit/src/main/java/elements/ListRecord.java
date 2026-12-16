package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a link to a Slack list record.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/list-record-element/}
 */
public class ListRecord {
    /**
     * A rich text block with a list record element in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.ListRecord.builder()
                        .fileId("F0123456789")
                        .build()))
                .build())));
        return block;
    }

    /**
     * A rich text block with a list record element that has a record_id, title, and URL, inside a sentence.
     */
    public static RichTextBlock example02() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Text.builder()
                                .text("Ron is fixing ")
                                .build(),
                        RichTextSectionElement.ListRecord.builder()
                                .fileId("F0123456789")
                                .recordId("Rec0123456789")
                                .text("Login times out on mobile")
                                .url("https://example.slack.com/lists/T0123456789/F0123456789?record_id=Rec0123456789")
                                .build(),
                        RichTextSectionElement.Text.builder()
                                .text(" this sprint.")
                                .build()))
                .build())));
        return block;
    }
}
