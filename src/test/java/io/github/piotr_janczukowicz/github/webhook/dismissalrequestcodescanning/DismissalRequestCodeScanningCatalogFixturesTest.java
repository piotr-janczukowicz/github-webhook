package io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DismissalRequestCodeScanningCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestCodeScanningCreatedEventIsCopied() {
        final GitHubWebhookDismissalRequestCodeScanningCreatedEvent fixture =
                DismissalRequestCodeScanningCatalogFixtures.webhookDismissalRequestCodeScanningCreatedEvent();

        assertThat(GitHubWebhookDismissalRequestCodeScanningCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestCodeScanningResponseSubmittedEventIsCopied() {
        final GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent fixture =
                DismissalRequestCodeScanningCatalogFixtures.webhookDismissalRequestCodeScanningResponseSubmittedEvent();

        assertThat(GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
