package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueDependenciesCatalogFixturesTest {

    @Test
    void webhookIssueDependenciesBlockedByAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueDependenciesBlockedByAddedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockedByAddedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueDependenciesBlockedByRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueDependenciesBlockedByRemovedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockedByRemovedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueDependenciesBlockingAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueDependenciesBlockingAddedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockingAddedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockingAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueDependenciesBlockingRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueDependenciesBlockingRemovedEvent fixture =
                IssueDependenciesCatalogFixtures.webhookIssueDependenciesBlockingRemovedEvent();

        assertThat(GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
