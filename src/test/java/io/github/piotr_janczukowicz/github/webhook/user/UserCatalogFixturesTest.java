package io.github.piotr_janczukowicz.github.webhook.user;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UserCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserCreatedEventIsCopied() {
        final GitHubWebhookUserCreatedEvent fixture = UserCatalogFixtures.webhookUserCreatedEvent();

        assertThat(GitHubWebhookUserCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserDeletedEventIsCopied() {
        final GitHubWebhookUserDeletedEvent fixture = UserCatalogFixtures.webhookUserDeletedEvent();

        assertThat(GitHubWebhookUserDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
