package io.github.piotr_janczukowicz.github.webhook.workflowdispatch;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkflowDispatchCatalogFixturesTest {

    @Test
    void webhookWorkflowDispatchEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowDispatchEvent fixture =
                WorkflowDispatchCatalogFixtures.webhookWorkflowDispatchEvent();

        assertThat(GitHubWebhookWorkflowDispatchEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
