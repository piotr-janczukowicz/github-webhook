package io.github.piotr_janczukowicz.github.webhook.repositoryimport;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class RepositoryImportCatalogFixtures {

    private RepositoryImportCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookRepositoryImportEvent webhookRepositoryImportEvent() {
        return GitHubWebhookRepositoryImportEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .status(GitHubWebhookRepositoryImportStatus.SUCCESS)
                .build();
    }
}
