package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowRunInProgressWorkflowRunConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion> {

    GitHubWebhookWorkflowRunInProgressWorkflowRunConclusionTest() {
        super(
                GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion.class,
                GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion::of,
                GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion::value,
                "unknown-value",
                GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion.UNRECOGNIZED);
    }
}
