package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentStatusCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppIsCopied() {
        final GitHubWebhookApp fixture = DeploymentStatusCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentIsCopied() {
        final GitHubWebhookDeployment fixture = DeploymentStatusCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentStatusCreatedCheckRunIsCopied() {
        final GitHubWebhookDeploymentStatusCreatedCheckRun fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedCheckRun();

        assertThat(GitHubWebhookDeploymentStatusCreatedCheckRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentStatusCreatedDeploymentStatusIsCopied() {
        final GitHubWebhookDeploymentStatusCreatedDeploymentStatus fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedDeploymentStatus();

        assertThat(GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppIsCopied() {
        final GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp();

        assertThat(GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentStatusCreatedEventIsCopied() {
        final GitHubWebhookDeploymentStatusCreatedEvent fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedEvent();

        assertThat(GitHubWebhookDeploymentStatusCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentWorkflowRunIsCopied() {
        final GitHubWebhookDeploymentWorkflowRun fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentWorkflowRun();

        assertThat(GitHubWebhookDeploymentWorkflowRunBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
