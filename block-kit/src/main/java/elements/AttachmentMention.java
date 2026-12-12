package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a rich app attachment or entity reference.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/attachment-mention-element/}
 */
public class AttachmentMention {
    /**
     * A rich text block with an attachment mention in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.AttachmentMention.builder()
                        .url("https://example.com/attachment")
                        .build()))
                .build())));
        return block;
    }
}
