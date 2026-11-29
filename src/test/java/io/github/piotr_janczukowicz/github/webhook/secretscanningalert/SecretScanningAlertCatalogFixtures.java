package io.github.piotr_janczukowicz.github.webhook.secretscanningalert;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class SecretScanningAlertCatalogFixtures {

    private SecretScanningAlertCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSecretScanningAlertAssignedEvent webhookSecretScanningAlertAssignedEvent() {
        return GitHubWebhookSecretScanningAlertAssignedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .assignee(CommonCatalogFixtures.webhookSimpleUser())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertCreatedEvent webhookSecretScanningAlertCreatedEvent() {
        return GitHubWebhookSecretScanningAlertCreatedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertMetadataCreatedEvent webhookSecretScanningAlertMetadataCreatedEvent() {
        return GitHubWebhookSecretScanningAlertMetadataCreatedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertMetadataRemovedEvent webhookSecretScanningAlertMetadataRemovedEvent() {
        return GitHubWebhookSecretScanningAlertMetadataRemovedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertPubliclyLeakedEvent webhookSecretScanningAlertPubliclyLeakedEvent() {
        return GitHubWebhookSecretScanningAlertPubliclyLeakedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertReopenedEvent webhookSecretScanningAlertReopenedEvent() {
        return GitHubWebhookSecretScanningAlertReopenedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertResolvedEvent webhookSecretScanningAlertResolvedEvent() {
        return GitHubWebhookSecretScanningAlertResolvedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertUnassignedEvent webhookSecretScanningAlertUnassignedEvent() {
        return GitHubWebhookSecretScanningAlertUnassignedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .assignee(CommonCatalogFixtures.webhookSimpleUser())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertValidatedEvent webhookSecretScanningAlertValidatedEvent() {
        return GitHubWebhookSecretScanningAlertValidatedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
