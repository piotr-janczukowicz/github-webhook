package io.github.piotr_janczukowicz.github.webhook.installation;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.List;

final class InstallationCatalogFixtures {

    private InstallationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookInstallationCreatedEvent webhookInstallationCreatedEvent() {
        return GitHubWebhookInstallationCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositories(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .requester(CommonCatalogFixtures.webhookUser())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookInstallationDeletedEvent webhookInstallationDeletedEvent() {
        return GitHubWebhookInstallationDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositories(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookInstallationNewPermissionsAcceptedEvent webhookInstallationNewPermissionsAcceptedEvent() {
        return GitHubWebhookInstallationNewPermissionsAcceptedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositories(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookInstallationSuspendEvent webhookInstallationSuspendEvent() {
        return GitHubWebhookInstallationSuspendEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositories(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookInstallationUnsuspendEvent webhookInstallationUnsuspendEvent() {
        return GitHubWebhookInstallationUnsuspendEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositories(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
