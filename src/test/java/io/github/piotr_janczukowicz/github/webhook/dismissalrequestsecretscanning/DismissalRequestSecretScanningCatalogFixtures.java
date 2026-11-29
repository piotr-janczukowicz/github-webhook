package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class DismissalRequestSecretScanningCatalogFixtures {

    private DismissalRequestSecretScanningCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDismissalRequestSecretScanningCancelledEvent
            webhookDismissalRequestSecretScanningCancelledEvent() {
        return GitHubWebhookDismissalRequestSecretScanningCancelledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestSecretScanningCompletedEvent
            webhookDismissalRequestSecretScanningCompletedEvent() {
        return GitHubWebhookDismissalRequestSecretScanningCompletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestSecretScanningCreatedEvent webhookDismissalRequestSecretScanningCreatedEvent() {
        return GitHubWebhookDismissalRequestSecretScanningCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestSecretScanningResponseDismissedEvent
            webhookDismissalRequestSecretScanningResponseDismissedEvent() {
        return GitHubWebhookDismissalRequestSecretScanningResponseDismissedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .exemptionResponse(CommonCatalogFixtures.webhookExemptionResponse())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEvent
            webhookDismissalRequestSecretScanningResponseSubmittedEvent() {
        return GitHubWebhookDismissalRequestSecretScanningResponseSubmittedEventBuilder.builder()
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
