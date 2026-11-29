package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DismissalRequestLicenseComplianceCatalogFixturesTest {

    @Test
    void webhookDismissalRequestLicenseComplianceCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent fixture =
                DismissalRequestLicenseComplianceCatalogFixtures
                        .webhookDismissalRequestLicenseComplianceCancelledEvent();

        assertThat(GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRequestLicenseComplianceCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestLicenseComplianceCreatedEvent fixture =
                DismissalRequestLicenseComplianceCatalogFixtures.webhookDismissalRequestLicenseComplianceCreatedEvent();

        assertThat(GitHubWebhookDismissalRequestLicenseComplianceCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRequestLicenseComplianceResponseSubmittedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent fixture =
                DismissalRequestLicenseComplianceCatalogFixtures
                        .webhookDismissalRequestLicenseComplianceResponseSubmittedEvent();

        assertThat(GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
