package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<
                GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent> {

    GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent.class,
                GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent::of,
                GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
