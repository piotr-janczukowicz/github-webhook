package io.github.piotr_janczukowicz.github.webhook.user;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UserCatalogFixturesTest {

    @Test
    void webhookUserCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUserCreatedEvent fixture = UserCatalogFixtures.webhookUserCreatedEvent();

        assertThat(GitHubWebhookUserCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookUserDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUserDeletedEvent fixture = UserCatalogFixtures.webhookUserDeletedEvent();

        assertThat(GitHubWebhookUserDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
