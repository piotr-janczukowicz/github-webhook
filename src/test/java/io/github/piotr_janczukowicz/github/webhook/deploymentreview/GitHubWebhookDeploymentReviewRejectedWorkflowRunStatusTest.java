package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentReviewRejectedWorkflowRunStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus> {

    GitHubWebhookDeploymentReviewRejectedWorkflowRunStatusTest() {
        super(
                GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus.class,
                GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus::of,
                GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus::value,
                "unknown-value",
                GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus.UNRECOGNIZED);
    }
}
