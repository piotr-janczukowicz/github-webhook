package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobConclusionTest extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobConclusion> {

    GitHubWebhookWorkflowJobConclusionTest() {
        super(
                GitHubWebhookWorkflowJobConclusion.class,
                GitHubWebhookWorkflowJobConclusion::of,
                GitHubWebhookWorkflowJobConclusion::value,
                "unknown-value",
                GitHubWebhookWorkflowJobConclusion.UNRECOGNIZED);
    }
}
