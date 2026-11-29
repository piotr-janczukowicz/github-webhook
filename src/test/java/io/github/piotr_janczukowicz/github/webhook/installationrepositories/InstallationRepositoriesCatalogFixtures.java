package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationRepositorySelection;
import java.util.List;

final class InstallationRepositoriesCatalogFixtures {

    private InstallationRepositoriesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookInstallationRepositoriesAddedEvent webhookInstallationRepositoriesAddedEvent() {
        return GitHubWebhookInstallationRepositoriesAddedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositoriesAdded(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repositoriesRemoved(List.of(webhookInstallationRepositoriesAddedRepositoriesRemoved()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositorySelection(GitHubWebhookInstallationRepositorySelection.ALL)
                .requester(CommonCatalogFixtures.webhookUser())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved
            webhookInstallationRepositoriesAddedRepositoriesRemoved() {
        return GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder.builder()
                .fullName("full_name")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .privateValue(true)
                .build();
    }

    static GitHubWebhookInstallationRepositoriesRemovedEvent webhookInstallationRepositoriesRemovedEvent() {
        return GitHubWebhookInstallationRepositoriesRemovedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repositoriesAdded(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repositoriesRemoved(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositorySelection(GitHubWebhookInstallationRepositorySelection.ALL)
                .requester(CommonCatalogFixtures.webhookUser())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
