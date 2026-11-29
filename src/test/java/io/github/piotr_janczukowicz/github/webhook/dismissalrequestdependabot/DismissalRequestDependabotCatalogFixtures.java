package io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class DismissalRequestDependabotCatalogFixtures {

    private DismissalRequestDependabotCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDismissalRequestDependabotCancelledEvent webhookDismissalRequestDependabotCancelledEvent() {
        return GitHubWebhookDismissalRequestDependabotCancelledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestDependabotCreatedEvent webhookDismissalRequestDependabotCreatedEvent() {
        return GitHubWebhookDismissalRequestDependabotCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDismissalRequestDependabotResponseSubmittedEvent
            webhookDismissalRequestDependabotResponseSubmittedEvent() {
        return GitHubWebhookDismissalRequestDependabotResponseSubmittedEventBuilder.builder()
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
