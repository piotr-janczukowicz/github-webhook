package io.github.piotr_janczukowicz.github.webhook.create;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CreateCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCreateEventIsCopied() {
        final GitHubWebhookCreateEvent fixture = CreateCatalogFixtures.webhookCreateEvent();

        assertThat(GitHubWebhookCreateEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
