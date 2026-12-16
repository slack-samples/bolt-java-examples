package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as an AI citation (file, external, web, message, or memory).
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/citation-element/}
 */
public class Citation {
    /**
     * A rich text block with a citation of a canvas, using a file details object.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Text.builder()
                                .text("The launch moved to March 4.")
                                .build(),
                        RichTextSectionElement.Citation.builder()
                                .url("https://example.slack.com/docs/T0123456789/F0123456789")
                                .text("Borant launch plan")
                                .index(1)
                                .isSlackUrl(true)
                                .details(RichTextSectionElement.Citation.Details.builder()
                                        .citationType("file")
                                        .descriptor("Canvas")
                                        .fileId("F0123456789")
                                        .build())
                                .build()))
                .build())));
        return block;
    }

    /**
     * A rich text block with two citations in one answer, using web and message details objects.
     */
    public static RichTextBlock example02() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Text.builder()
                                .text("Borant's support hours are 8 AM to 6 PM Central")
                                .build(),
                        RichTextSectionElement.Citation.builder()
                                .url("https://example.com/support")
                                .text("Borant support")
                                .index(1)
                                .details(RichTextSectionElement.Citation.Details.builder()
                                        .citationType("web")
                                        .displayName("example.com")
                                        .title("Borant support")
                                        .snippet("Our support team is available weekdays from 8 AM to 6 PM Central.")
                                        .build())
                                .build(),
                        RichTextSectionElement.Text.builder()
                                .text(", and weekend coverage starts next month")
                                .build(),
                        RichTextSectionElement.Citation.builder()
                                .url("https://example.slack.com/archives/C0123456789/p1720710212123456")
                                .text("Message in #help-desk")
                                .index(2)
                                .isSlackUrl(true)
                                .details(RichTextSectionElement.Citation.Details.builder()
                                        .citationType("message")
                                        .channel("C0123456789")
                                        .messageTs("1720710212.123456")
                                        .build())
                                .build(),
                        RichTextSectionElement.Text.builder().text(".").build()))
                .build())));
        return block;
    }
}
