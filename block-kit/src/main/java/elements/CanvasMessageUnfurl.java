package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as an inline preview of a message inside a canvas message.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/canvas-message-unfurl-element/}
 */
public class CanvasMessageUnfurl {
    /**
     * A rich text block with a canvas message unfurl in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.CanvasMessageUnfurl.builder()
                        .rootMessageTs("1783613573")
                        .rootMessageChannel("CABCDEFGHI")
                        .build()))
                .build())));
        return block;
    }
}
