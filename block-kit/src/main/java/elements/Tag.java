package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextListElement;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a colored tag or pill.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/tag-element/}
 */
public class Tag {
    /**
     * A rich text block with a tag without a color.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Tag.builder().text("In progress").build()))
                .build())));
        return block;
    }

    /**
     * A rich text block with tags in different colors after a line of text.
     */
    public static RichTextBlock example02() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Text.builder()
                                .text("Login times out on mobile ")
                                .build(),
                        RichTextSectionElement.Tag.builder()
                                .text("Bug")
                                .color("red")
                                .build(),
                        RichTextSectionElement.Text.builder().text(" ").build(),
                        RichTextSectionElement.Tag.builder()
                                .text("In review")
                                .color("yellow")
                                .build(),
                        RichTextSectionElement.Text.builder().text(" ").build(),
                        RichTextSectionElement.Tag.builder()
                                .text("Mobile")
                                .color("blue")
                                .build()))
                .build())));
        return block;
    }

    /**
     * A rich text block with a bulleted list that has a status tag on each item.
     */
    public static RichTextBlock example03() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextListElement.builder()
                .style("bullet")
                .elements(List.of(
                        RichTextSectionElement.builder()
                                .elements(List.of(
                                        RichTextSectionElement.Text.builder()
                                                .text("Billing page redesign ")
                                                .build(),
                                        RichTextSectionElement.Tag.builder()
                                                .text("Shipped")
                                                .color("green")
                                                .build()))
                                .build(),
                        RichTextSectionElement.builder()
                                .elements(List.of(
                                        RichTextSectionElement.Text.builder()
                                                .text("Search filters ")
                                                .build(),
                                        RichTextSectionElement.Tag.builder()
                                                .text("In progress")
                                                .color("indigo")
                                                .build()))
                                .build(),
                        RichTextSectionElement.builder()
                                .elements(List.of(
                                        RichTextSectionElement.Text.builder()
                                                .text("Dark mode for reports ")
                                                .build(),
                                        RichTextSectionElement.Tag.builder()
                                                .text("Not started")
                                                .color("gray")
                                                .build()))
                                .build()))
                .build())));
        return block;
    }
}
