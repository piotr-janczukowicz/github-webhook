package io.github.piotr_janczukowicz.github.webhook.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentCatalogFixturesTest {

    @Test
    void webhookApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookApp fixture = DeploymentCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeployment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployment fixture = DeploymentCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentCreatedEvent fixture = DeploymentCatalogFixtures.webhookDeploymentCreatedEvent();

        assertThat(GitHubWebhookDeploymentCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentWorkflowRun fixture = DeploymentCatalogFixtures.webhookDeploymentWorkflowRun();

        assertThat(GitHubWebhookDeploymentWorkflowRunBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
