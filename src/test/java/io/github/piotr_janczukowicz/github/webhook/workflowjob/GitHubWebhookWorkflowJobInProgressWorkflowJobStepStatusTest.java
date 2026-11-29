package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus> {

    GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatusTest() {
        super(
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus.class,
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus::of,
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus::value,
                "unknown-value",
                GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus.UNRECOGNIZED);
    }
}
