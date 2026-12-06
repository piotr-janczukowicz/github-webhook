package io.github.piotr_janczukowicz.github.webhook.publicevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PublicCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicEventIsCopied() {
        final GitHubWebhookPublicEvent fixture = PublicCatalogFixtures.webhookPublicEvent();

        assertThat(GitHubWebhookPublicEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
