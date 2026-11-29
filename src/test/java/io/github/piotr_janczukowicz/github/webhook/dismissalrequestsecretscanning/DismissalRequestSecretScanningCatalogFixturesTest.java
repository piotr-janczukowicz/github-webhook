package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DismissalRequestSecretScanningCatalogFixturesTest {

    @Test
    void webhookDismissalRequestSecretScanningCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestSecretScanningCancelledEvent fixture =
                DismissalRequestSecretScanningCatalogFixtures.webhookDismissalRequestSecretScanningCancelledEvent();

        assertThat(GitHubWebhookDismissalRequestSecretScanningCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRequestSecretScanningCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestSecretScanningCompletedEvent fixture =
                DismissalRequestSecretScanningCatalogFixtures.webhookDismissalRequestSecretScanningCompletedEvent();

        assertThat(GitHubWebhookDismissalRequestSecretScanningCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRequestSecretScanningCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestSecretScanningCreatedEvent fixture =
                DismissalRequestSecretScanningCatalogFixtures.webhookDismissalRequestSecretScanningCreatedEvent();

        assertThat(GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRequestSecretScanningResponseDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestSecretScanningResponseDismissedEvent fixture =
                DismissalRequestSecretScanningCatalogFixtures
                        .webhookDismissalRequestSecretScanningResponseDismissedEvent();

        assertThat(GitHubWebhookDismissalRequestSecretScanningResponseDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRequestSecretScanningResponseSubmittedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent fixture =
                DismissalRequestSecretScanningCatalogFixtures
                        .webhookDismissalRequestSecretScanningResponseSubmittedEvent();

        assertThat(GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
