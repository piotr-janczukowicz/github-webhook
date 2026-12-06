package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InstallationRepositoriesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationRepositoriesAddedEventIsCopied() {
        final GitHubWebhookInstallationRepositoriesAddedEvent fixture =
                InstallationRepositoriesCatalogFixtures.webhookInstallationRepositoriesAddedEvent();

        assertThat(GitHubWebhookInstallationRepositoriesAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationRepositoriesAddedRepositoriesRemovedIsCopied() {
        final GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved fixture =
                InstallationRepositoriesCatalogFixtures.webhookInstallationRepositoriesAddedRepositoriesRemoved();

        assertThat(GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationRepositoriesRemovedEventIsCopied() {
        final GitHubWebhookInstallationRepositoriesRemovedEvent fixture =
                InstallationRepositoriesCatalogFixtures.webhookInstallationRepositoriesRemovedEvent();

        assertThat(GitHubWebhookInstallationRepositoriesRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
