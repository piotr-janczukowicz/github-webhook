package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class DismissalRequestLicenseComplianceCatalogFixtures {

    private DismissalRequestLicenseComplianceCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDismissalRequestLicenseComplianceCancelledEvent
            webhookDismissalRequestLicenseComplianceCancelledEvent() {
        return GitHubWebhookDismissalRequestLicenseComplianceCancelledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestLicenseComplianceCreatedEvent
            webhookDismissalRequestLicenseComplianceCreatedEvent() {
        return GitHubWebhookDismissalRequestLicenseComplianceCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEvent
            webhookDismissalRequestLicenseComplianceResponseSubmittedEvent() {
        return GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .exemptionResponse(CommonCatalogFixtures.webhookExemptionResponse())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
