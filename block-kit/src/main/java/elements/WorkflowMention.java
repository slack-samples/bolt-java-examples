package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a link to a workflow.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/workflow-mention-element/}
 */
public class WorkflowMention {
    /**
     * A rich text block with a workflow mention in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.WorkflowMention.builder()
                        .workflowId("Wf123ABC456")
                        .functionTriggerId("Ft123ABC456")
                        .text("Run workflow")
                        .build()))
                .build())));
        return block;
    }
}
