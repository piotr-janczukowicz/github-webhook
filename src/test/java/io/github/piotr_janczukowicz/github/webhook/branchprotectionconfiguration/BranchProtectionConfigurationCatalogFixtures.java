package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class BranchProtectionConfigurationCatalogFixtures {

    private BranchProtectionConfigurationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookBranchProtectionConfigurationDisabledEvent webhookBranchProtectionConfigurationDisabledEvent() {
        return GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookBranchProtectionConfigurationEnabledEvent webhookBranchProtectionConfigurationEnabledEvent() {
        return GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
