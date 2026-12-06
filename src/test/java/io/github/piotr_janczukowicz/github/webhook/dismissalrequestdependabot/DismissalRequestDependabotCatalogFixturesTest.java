package io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DismissalRequestDependabotCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestDependabotCancelledEventIsCopied() {
        final GitHubWebhookDismissalRequestDependabotCancelledEvent fixture =
                DismissalRequestDependabotCatalogFixtures.webhookDismissalRequestDependabotCancelledEvent();

        assertThat(GitHubWebhookDismissalRequestDependabotCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestDependabotCreatedEventIsCopied() {
        final GitHubWebhookDismissalRequestDependabotCreatedEvent fixture =
                DismissalRequestDependabotCatalogFixtures.webhookDismissalRequestDependabotCreatedEvent();

        assertThat(GitHubWebhookDismissalRequestDependabotCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestDependabotResponseSubmittedEventIsCopied() {
        final GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent fixture =
                DismissalRequestDependabotCatalogFixtures.webhookDismissalRequestDependabotResponseSubmittedEvent();

        assertThat(GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
