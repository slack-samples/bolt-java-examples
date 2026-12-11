package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a Work Object reference.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/work-object-mention-element/}
 */
public class WorkObjectMention {
    /**
     * A rich text block with a work object mention in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.WorkObjectMention.builder()
                        .entityId("E123ABC456")
                        .appId("A123ABC456")
                        .text("Work object")
                        .url("https://example.com/work-object")
                        .build()))
                .build())));
        return block;
    }
}
