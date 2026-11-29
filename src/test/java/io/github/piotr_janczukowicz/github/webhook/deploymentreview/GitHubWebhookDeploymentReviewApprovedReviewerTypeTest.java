package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentReviewApprovedReviewerTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDeploymentReviewApprovedReviewerType> {

    GitHubWebhookDeploymentReviewApprovedReviewerTypeTest() {
        super(
                GitHubWebhookDeploymentReviewApprovedReviewerType.class,
                GitHubWebhookDeploymentReviewApprovedReviewerType::of,
                GitHubWebhookDeploymentReviewApprovedReviewerType::value,
                "unknown-value",
                GitHubWebhookDeploymentReviewApprovedReviewerType.UNRECOGNIZED);
    }
}
