package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DismissalRequestLicenseComplianceCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestLicenseComplianceCancelledEventIsCopied() {
        final GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent fixture =
                DismissalRequestLicenseComplianceCatalogFixtures
                        .webhookDismissalRequestLicenseComplianceCancelledEvent();

        assertThat(GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestLicenseComplianceCreatedEventIsCopied() {
        final GitHubWebhookDismissalRequestLicenseComplianceCreatedEvent fixture =
                DismissalRequestLicenseComplianceCatalogFixtures.webhookDismissalRequestLicenseComplianceCreatedEvent();

        assertThat(GitHubWebhookDismissalRequestLicenseComplianceCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRequestLicenseComplianceResponseSubmittedEventIsCopied() {
        final GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent fixture =
                DismissalRequestLicenseComplianceCatalogFixtures
                        .webhookDismissalRequestLicenseComplianceResponseSubmittedEvent();

        assertThat(GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
