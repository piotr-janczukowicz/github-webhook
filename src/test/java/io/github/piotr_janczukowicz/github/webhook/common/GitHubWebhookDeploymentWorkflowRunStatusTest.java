package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentWorkflowRunStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDeploymentWorkflowRunStatus> {

    GitHubWebhookDeploymentWorkflowRunStatusTest() {
        super(
                GitHubWebhookDeploymentWorkflowRunStatus.class,
                GitHubWebhookDeploymentWorkflowRunStatus::of,
                GitHubWebhookDeploymentWorkflowRunStatus::value,
                "unknown-value",
                GitHubWebhookDeploymentWorkflowRunStatus.UNRECOGNIZED);
    }
}
