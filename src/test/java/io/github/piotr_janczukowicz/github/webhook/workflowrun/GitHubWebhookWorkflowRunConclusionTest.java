package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowRunConclusionTest extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowRunConclusion> {

    GitHubWebhookWorkflowRunConclusionTest() {
        super(
                GitHubWebhookWorkflowRunConclusion.class,
                GitHubWebhookWorkflowRunConclusion::of,
                GitHubWebhookWorkflowRunConclusion::value,
                "unknown-value",
                GitHubWebhookWorkflowRunConclusion.UNRECOGNIZED);
    }
}
