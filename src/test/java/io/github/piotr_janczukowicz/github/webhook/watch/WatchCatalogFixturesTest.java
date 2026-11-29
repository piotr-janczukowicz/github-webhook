package io.github.piotr_janczukowicz.github.webhook.watch;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WatchCatalogFixturesTest {

    @Test
    void webhookWatchStartedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWatchStartedEvent fixture = WatchCatalogFixtures.webhookWatchStartedEvent();

        assertThat(GitHubWebhookWatchStartedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
