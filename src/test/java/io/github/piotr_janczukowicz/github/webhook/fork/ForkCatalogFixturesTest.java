package io.github.piotr_janczukowicz.github.webhook.fork;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ForkCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookForkEventIsCopied() {
        final GitHubWebhookForkEvent fixture = ForkCatalogFixtures.webhookForkEvent();

        assertThat(GitHubWebhookForkEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitHubWebhookRepository fixture = ForkCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
