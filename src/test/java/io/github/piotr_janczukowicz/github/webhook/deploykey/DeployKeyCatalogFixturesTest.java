package io.github.piotr_janczukowicz.github.webhook.deploykey;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeployKeyCatalogFixturesTest {

    @Test
    void webhookDeployKeyCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployKeyCreatedEvent fixture = DeployKeyCatalogFixtures.webhookDeployKeyCreatedEvent();

        assertThat(GitHubWebhookDeployKeyCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeployKeyCreatedKey_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployKeyCreatedKey fixture = DeployKeyCatalogFixtures.webhookDeployKeyCreatedKey();

        assertThat(GitHubWebhookDeployKeyCreatedKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeployKeyDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployKeyDeletedEvent fixture = DeployKeyCatalogFixtures.webhookDeployKeyDeletedEvent();

        assertThat(GitHubWebhookDeployKeyDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
