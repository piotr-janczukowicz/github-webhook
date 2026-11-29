package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentStatusCreatedCheckRunStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDeploymentStatusCreatedCheckRunStatus> {

    GitHubWebhookDeploymentStatusCreatedCheckRunStatusTest() {
        super(
                GitHubWebhookDeploymentStatusCreatedCheckRunStatus.class,
                GitHubWebhookDeploymentStatusCreatedCheckRunStatus::of,
                GitHubWebhookDeploymentStatusCreatedCheckRunStatus::value,
                "unknown-value",
                GitHubWebhookDeploymentStatusCreatedCheckRunStatus.UNRECOGNIZED);
    }
}
