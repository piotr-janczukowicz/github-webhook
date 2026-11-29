package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion> {

    GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusionTest() {
        super(
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.class,
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion::of,
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion::value,
                "unknown-value",
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.UNRECOGNIZED);
    }
}
