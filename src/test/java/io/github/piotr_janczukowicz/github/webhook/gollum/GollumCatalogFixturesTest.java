package io.github.piotr_janczukowicz.github.webhook.gollum;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GollumCatalogFixturesTest {

    @Test
    void webhookGollumEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookGollumEvent fixture = GollumCatalogFixtures.webhookGollumEvent();

        assertThat(GitHubWebhookGollumEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookGollumPage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookGollumPage fixture = GollumCatalogFixtures.webhookGollumPage();

        assertThat(GitHubWebhookGollumPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
