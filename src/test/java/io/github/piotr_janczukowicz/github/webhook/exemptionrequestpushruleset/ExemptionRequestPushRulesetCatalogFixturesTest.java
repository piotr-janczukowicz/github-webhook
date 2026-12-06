package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ExemptionRequestPushRulesetCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestPushRulesetCancelledEventIsCopied() {
        final GitHubWebhookExemptionRequestPushRulesetCancelledEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetCancelledEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestPushRulesetCompletedEventIsCopied() {
        final GitHubWebhookExemptionRequestPushRulesetCompletedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetCompletedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestPushRulesetCreatedEventIsCopied() {
        final GitHubWebhookExemptionRequestPushRulesetCreatedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetCreatedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestPushRulesetResponseDismissedEventIsCopied() {
        final GitHubWebhookExemptionRequestPushRulesetResponseDismissedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetResponseDismissedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetResponseDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestPushRulesetResponseSubmittedEventIsCopied() {
        final GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEvent fixture =
                ExemptionRequestPushRulesetCatalogFixtures.webhookExemptionRequestPushRulesetResponseSubmittedEvent();

        assertThat(GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
