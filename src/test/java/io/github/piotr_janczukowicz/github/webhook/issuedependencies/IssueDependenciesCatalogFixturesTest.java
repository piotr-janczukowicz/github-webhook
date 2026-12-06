package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueDependenciesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueDependenciesBlockedByAddedEventIsCopied() {
        final GitHubWebhookIssueDependenciesBlockedByAddedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockedByAddedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueDependenciesBlockedByRemovedEventIsCopied() {
        final GitHubWebhookIssueDependenciesBlockedByRemovedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockedByRemovedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueDependenciesBlockingAddedEventIsCopied() {
        final GitHubWebhookIssueDependenciesBlockingAddedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockingAddedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockingAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueDependenciesBlockingRemovedEventIsCopied() {
        final GitHubWebhookIssueDependenciesBlockingRemovedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockingRemovedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
