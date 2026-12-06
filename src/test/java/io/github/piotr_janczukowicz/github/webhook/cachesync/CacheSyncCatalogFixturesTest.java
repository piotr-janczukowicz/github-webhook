package io.github.piotr_janczukowicz.github.webhook.cachesync;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CacheSyncCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCacheSyncEventIsCopied() {
        final GitHubWebhookCacheSyncEvent fixture = CacheSyncCatalogFixtures.webhookCacheSyncEvent();

        assertThat(GitHubWebhookCacheSyncEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
