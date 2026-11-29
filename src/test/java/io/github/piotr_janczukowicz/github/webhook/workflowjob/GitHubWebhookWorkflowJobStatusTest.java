package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowJobStatusTest extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowJobStatus> {

    GitHubWebhookWorkflowJobStatusTest() {
        super(
                GitHubWebhookWorkflowJobStatus.class,
                GitHubWebhookWorkflowJobStatus::of,
                GitHubWebhookWorkflowJobStatus::value,
                "unknown-value",
                GitHubWebhookWorkflowJobStatus.UNRECOGNIZED);
    }
}
