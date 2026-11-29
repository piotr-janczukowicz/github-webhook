package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus> {

    GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatusTest() {
        super(
                GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus.class,
                GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus::of,
                GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus::value,
                "unknown-value",
                GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus.UNRECOGNIZED);
    }
}
