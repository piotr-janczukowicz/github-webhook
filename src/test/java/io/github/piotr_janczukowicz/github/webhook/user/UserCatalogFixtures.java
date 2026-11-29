package io.github.piotr_janczukowicz.github.webhook.user;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class UserCatalogFixtures {

    private UserCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookUserCreatedEvent webhookUserCreatedEvent() {
        return GitHubWebhookUserCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookUserDeletedEvent webhookUserDeletedEvent() {
        return GitHubWebhookUserDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }
}
