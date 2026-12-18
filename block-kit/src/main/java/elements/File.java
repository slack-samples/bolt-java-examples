package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a link to a Slack file.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/file-element/}
 */
public class File {
    /**
     * A rich text block with a file element in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.File.builder()
                        .fileId("F0123456789")
                        .build()))
                .build())));
        return block;
    }

    /**
     * A rich text block with a file element that has a title and URL, inside a sentence.
     */
    public static RichTextBlock example02() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Text.builder()
                                .text("The signed contract is ")
                                .build(),
                        RichTextSectionElement.File.builder()
                                .fileId("F0123456789")
                                .text("borant-contract.pdf")
                                .url("https://example.slack.com/files/U0123456789/F0123456789/borant-contract.pdf")
                                .build(),
                        RichTextSectionElement.Text.builder().text(".").build()))
                .build())));
        return block;
    }
}
