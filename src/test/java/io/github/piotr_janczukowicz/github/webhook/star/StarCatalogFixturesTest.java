package io.github.piotr_janczukowicz.github.webhook.star;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class StarCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStarCreatedEventIsCopied() {
        final GitHubWebhookStarCreatedEvent fixture = StarCatalogFixtures.webhookStarCreatedEvent();

        assertThat(GitHubWebhookStarCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStarDeletedEventIsCopied() {
        final GitHubWebhookStarDeletedEvent fixture = StarCatalogFixtures.webhookStarDeletedEvent();

        assertThat(GitHubWebhookStarDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
