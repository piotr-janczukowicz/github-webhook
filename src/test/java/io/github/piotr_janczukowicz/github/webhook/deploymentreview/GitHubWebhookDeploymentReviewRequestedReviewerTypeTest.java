package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentReviewRequestedReviewerTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDeploymentReviewRequestedReviewerType> {

    GitHubWebhookDeploymentReviewRequestedReviewerTypeTest() {
        super(
                GitHubWebhookDeploymentReviewRequestedReviewerType.class,
                GitHubWebhookDeploymentReviewRequestedReviewerType::of,
                GitHubWebhookDeploymentReviewRequestedReviewerType::value,
                "unknown-value",
                GitHubWebhookDeploymentReviewRequestedReviewerType.UNRECOGNIZED);
    }
}
