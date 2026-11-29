package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus> {

    GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatusTest() {
        super(
                GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus.class,
                GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus::of,
                GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus::value,
                "unknown-value",
                GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus.UNRECOGNIZED);
    }
}
