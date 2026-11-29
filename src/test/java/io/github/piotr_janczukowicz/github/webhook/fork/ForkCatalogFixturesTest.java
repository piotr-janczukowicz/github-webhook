package io.github.piotr_janczukowicz.github.webhook.fork;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ForkCatalogFixturesTest {

    @Test
    void webhookForkEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookForkEvent fixture = ForkCatalogFixtures.webhookForkEvent();

        assertThat(GitHubWebhookForkEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepository fixture = ForkCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
