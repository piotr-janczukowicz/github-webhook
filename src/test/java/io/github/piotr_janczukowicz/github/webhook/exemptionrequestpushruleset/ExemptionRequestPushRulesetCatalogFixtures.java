package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class ExemptionRequestPushRulesetCatalogFixtures {

    private ExemptionRequestPushRulesetCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookExemptionRequestPushRulesetCancelledEvent webhookExemptionRequestPushRulesetCancelledEvent() {
        return GitHubWebhookExemptionRequestPushRulesetCancelledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookExemptionRequestPushRulesetCompletedEvent webhookExemptionRequestPushRulesetCompletedEvent() {
        return GitHubWebhookExemptionRequestPushRulesetCompletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookExemptionRequestPushRulesetCreatedEvent webhookExemptionRequestPushRulesetCreatedEvent() {
        return GitHubWebhookExemptionRequestPushRulesetCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookExemptionRequestPushRulesetResponseDismissedEvent
            webhookExemptionRequestPushRulesetResponseDismissedEvent() {
        return GitHubWebhookExemptionRequestPushRulesetResponseDismissedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .exemptionRequest(CommonCatalogFixtures.webhookExemptionRequest())
                .exemptionResponse(CommonCatalogFixtures.webhookExemptionResponse())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEvent
            webhookExemptionRequestPushRulesetResponseSubmittedEvent() {
        return GitHubWebhookExemptionRequestPushRulesetResponseSubmittedEventBuilder.builder()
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
