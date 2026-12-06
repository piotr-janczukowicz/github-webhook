package io.github.piotr_janczukowicz.github.webhook.delete;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeleteCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeleteEventIsCopied() {
        final GitHubWebhookDeleteEvent fixture = DeleteCatalogFixtures.webhookDeleteEvent();

        assertThat(GitHubWebhookDeleteEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
