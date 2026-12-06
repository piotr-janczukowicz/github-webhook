package io.github.piotr_janczukowicz.github.webhook.gollum;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GollumCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookGollumEventIsCopied() {
        final GitHubWebhookGollumEvent fixture = GollumCatalogFixtures.webhookGollumEvent();

        assertThat(GitHubWebhookGollumEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookGollumPageIsCopied() {
        final GitHubWebhookGollumPage fixture = GollumCatalogFixtures.webhookGollumPage();

        assertThat(GitHubWebhookGollumPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
