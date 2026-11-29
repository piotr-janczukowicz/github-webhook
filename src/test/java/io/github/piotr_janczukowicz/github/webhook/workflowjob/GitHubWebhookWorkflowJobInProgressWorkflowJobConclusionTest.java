package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobInProgressWorkflowJobConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion> {

    GitHubWebhookWorkflowJobInProgressWorkflowJobConclusionTest() {
        super(
                GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion.class,
                GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion::of,
                GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion::value,
                "unknown-value",
                GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion.UNRECOGNIZED);
    }
}
