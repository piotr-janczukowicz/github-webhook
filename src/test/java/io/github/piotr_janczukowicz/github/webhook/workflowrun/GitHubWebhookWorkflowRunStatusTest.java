package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowRunStatusTest extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowRunStatus> {

    GitHubWebhookWorkflowRunStatusTest() {
        super(
                GitHubWebhookWorkflowRunStatus.class,
                GitHubWebhookWorkflowRunStatus::of,
                GitHubWebhookWorkflowRunStatus::value,
                "unknown-value",
                GitHubWebhookWorkflowRunStatus.UNRECOGNIZED);
    }
}
