package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobInProgressWorkflowJobStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobInProgressWorkflowJobStatus> {

    GitHubWebhookWorkflowJobInProgressWorkflowJobStatusTest() {
        super(
                GitHubWebhookWorkflowJobInProgressWorkflowJobStatus.class,
                GitHubWebhookWorkflowJobInProgressWorkflowJobStatus::of,
                GitHubWebhookWorkflowJobInProgressWorkflowJobStatus::value,
                "unknown-value",
                GitHubWebhookWorkflowJobInProgressWorkflowJobStatus.UNRECOGNIZED);
    }
}
