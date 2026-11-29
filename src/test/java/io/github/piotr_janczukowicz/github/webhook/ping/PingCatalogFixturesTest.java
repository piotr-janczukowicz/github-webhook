package io.github.piotr_janczukowicz.github.webhook.ping;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PingCatalogFixturesTest {

    @Test
    void webhookHookResponse_shouldEqualItsBuilderCopy() {
        final GitHubWebhookHookResponse fixture = PingCatalogFixtures.webhookHookResponse();

        assertThat(GitHubWebhookHookResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPingEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPingEvent fixture = PingCatalogFixtures.webhookPingEvent();

        assertThat(GitHubWebhookPingEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPingHook_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPingHook fixture = PingCatalogFixtures.webhookPingHook();

        assertThat(GitHubWebhookPingHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPingHookConfig_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPingHookConfig fixture = PingCatalogFixtures.webhookPingHookConfig();

        assertThat(GitHubWebhookPingHookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
