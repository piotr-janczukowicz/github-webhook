package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentStatusCatalogFixturesTest {

    @Test
    void webhookApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookApp fixture = DeploymentStatusCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeployment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployment fixture = DeploymentStatusCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentStatusCreatedCheckRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentStatusCreatedCheckRun fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedCheckRun();

        assertThat(GitHubWebhookDeploymentStatusCreatedCheckRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentStatusCreatedDeploymentStatus_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentStatusCreatedDeploymentStatus fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedDeploymentStatus();

        assertThat(GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp();

        assertThat(GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentStatusCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentStatusCreatedEvent fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedEvent();

        assertThat(GitHubWebhookDeploymentStatusCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentWorkflowRun fixture =
                DeploymentStatusCatalogFixtures.webhookDeploymentWorkflowRun();

        assertThat(GitHubWebhookDeploymentWorkflowRunBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
