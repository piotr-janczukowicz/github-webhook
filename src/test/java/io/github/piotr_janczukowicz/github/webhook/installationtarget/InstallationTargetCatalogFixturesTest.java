package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InstallationTargetCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationTargetRenamedAccountIsCopied() {
        final GitHubWebhookInstallationTargetRenamedAccount fixture =
                InstallationTargetCatalogFixtures.webhookInstallationTargetRenamedAccount();

        assertThat(GitHubWebhookInstallationTargetRenamedAccountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationTargetRenamedChangesIsCopied() {
        final GitHubWebhookInstallationTargetRenamedChanges fixture =
                InstallationTargetCatalogFixtures.webhookInstallationTargetRenamedChanges();

        assertThat(GitHubWebhookInstallationTargetRenamedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationTargetRenamedEventIsCopied() {
        final GitHubWebhookInstallationTargetRenamedEvent fixture =
                InstallationTargetCatalogFixtures.webhookInstallationTargetRenamedEvent();

        assertThat(GitHubWebhookInstallationTargetRenamedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
