package io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class DismissalRequestCodeScanningCatalogFixtures {

    private DismissalRequestCodeScanningCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDismissalRequestCodeScanningCreatedEvent webhookDismissalRequestCodeScanningCreatedEvent() {
        return GitHubWebhookDismissalRequestCodeScanningCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEvent
            webhookDismissalRequestCodeScanningResponseSubmittedEvent() {
        return GitHubWebhookDismissalRequestCodeScanningResponseSubmittedEventBuilder.builder()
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
