package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RegistryPackageCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNugetMetadataValueDetailsIsCopied() {
        final GitHubWebhookNugetMetadataValueDetails fixture =
                RegistryPackageCatalogFixtures.webhookNugetMetadataValueDetails();

        assertThat(GitHubWebhookNugetMetadataValueDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedEventIsCopied() {
        final GitHubWebhookRegistryPackagePublishedEvent fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedEvent();

        assertThat(GitHubWebhookRegistryPackagePublishedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedRegistryPackageIsCopied() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackage fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackage();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedRegistryPackagePackageVersionIsCopied() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackagePackageVersion();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataIsCopied() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata fixture =
                RegistryPackageCatalogFixtures
                        .webhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataIsCopied() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata fixture =
                RegistryPackageCatalogFixtures
                        .webhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseIsCopied() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackagePackageVersionRelease();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackagePublishedRegistryPackageRegistryIsCopied() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackageRegistry();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackageUpdatedEventIsCopied() {
        final GitHubWebhookRegistryPackageUpdatedEvent fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedEvent();

        assertThat(GitHubWebhookRegistryPackageUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackageUpdatedRegistryPackageIsCopied() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackage fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackage();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackageUpdatedRegistryPackageOwnerIsCopied() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackageOwner();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackageUpdatedRegistryPackagePackageVersionIsCopied() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersion();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileIsCopied() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseIsCopied() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
