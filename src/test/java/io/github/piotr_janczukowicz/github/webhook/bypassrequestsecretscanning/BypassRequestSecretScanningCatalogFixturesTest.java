package io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BypassRequestSecretScanningCatalogFixturesTest {

    @Test
    void webhookBypassRequestSecretScanningCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBypassRequestSecretScanningCancelledEvent fixture =
                BypassRequestSecretScanningCatalogFixtures.webhookBypassRequestSecretScanningCancelledEvent();

        assertThat(GitHubWebhookBypassRequestSecretScanningCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBypassRequestSecretScanningCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBypassRequestSecretScanningCompletedEvent fixture =
                BypassRequestSecretScanningCatalogFixtures.webhookBypassRequestSecretScanningCompletedEvent();

        assertThat(GitHubWebhookBypassRequestSecretScanningCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBypassRequestSecretScanningCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBypassRequestSecretScanningCreatedEvent fixture =
                BypassRequestSecretScanningCatalogFixtures.webhookBypassRequestSecretScanningCreatedEvent();

        assertThat(GitHubWebhookBypassRequestSecretScanningCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBypassRequestSecretScanningResponseDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBypassRequestSecretScanningResponseDismissedEvent fixture =
                BypassRequestSecretScanningCatalogFixtures.webhookBypassRequestSecretScanningResponseDismissedEvent();

        assertThat(GitHubWebhookBypassRequestSecretScanningResponseDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBypassRequestSecretScanningResponseSubmittedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBypassRequestSecretScanningResponseSubmittedEvent fixture =
                BypassRequestSecretScanningCatalogFixtures.webhookBypassRequestSecretScanningResponseSubmittedEvent();

        assertThat(GitHubWebhookBypassRequestSecretScanningResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
