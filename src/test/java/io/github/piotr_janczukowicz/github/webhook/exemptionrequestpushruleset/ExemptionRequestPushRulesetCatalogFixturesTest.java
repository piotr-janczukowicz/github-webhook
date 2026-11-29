package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ExemptionRequestPushRulesetCatalogFixturesTest {

    @Test
    void webhookExemptionRequestPushRulesetCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequestPushRulesetCancelledEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetCancelledEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookExemptionRequestPushRulesetCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequestPushRulesetCompletedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetCompletedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookExemptionRequestPushRulesetCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequestPushRulesetCreatedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetCreatedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookExemptionRequestPushRulesetResponseDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequestPushRulesetResponseDismissedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetResponseDismissedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetResponseDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookExemptionRequestPushRulesetResponseSubmittedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetResponseSubmittedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
