package io.github.piotr_janczukowicz.github.webhook.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppIsCopied() {
        final GitHubWebhookApp fixture = DeploymentCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentIsCopied() {
        final GitHubWebhookDeployment fixture = DeploymentCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentCreatedEventIsCopied() {
        final GitHubWebhookDeploymentCreatedEvent fixture = DeploymentCatalogFixtures.webhookDeploymentCreatedEvent();

        assertThat(GitHubWebhookDeploymentCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentWorkflowRunIsCopied() {
        final GitHubWebhookDeploymentWorkflowRun fixture = DeploymentCatalogFixtures.webhookDeploymentWorkflowRun();

        assertThat(GitHubWebhookDeploymentWorkflowRunBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
