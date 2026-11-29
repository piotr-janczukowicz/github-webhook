package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RegistryPackageCatalogFixturesTest {

    @Test
    void webhookNugetMetadataValueDetails_shouldEqualItsBuilderCopy() {
        final GitHubWebhookNugetMetadataValueDetails fixture =
                RegistryPackageCatalogFixtures.webhookNugetMetadataValueDetails();

        assertThat(GitHubWebhookNugetMetadataValueDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedEvent fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedEvent();

        assertThat(GitHubWebhookRegistryPackagePublishedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedRegistryPackage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackage fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackage();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedRegistryPackagePackageVersion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackagePackageVersion();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata fixture =
                RegistryPackageCatalogFixtures
                        .webhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata fixture =
                RegistryPackageCatalogFixtures
                        .webhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedRegistryPackagePackageVersionRelease_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackagePackageVersionRelease();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackagePublishedRegistryPackageRegistry_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackageRegistry();

        assertThat(GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackageUpdatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackageUpdatedEvent fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedEvent();

        assertThat(GitHubWebhookRegistryPackageUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackageUpdatedRegistryPackage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackage fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackage();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackageUpdatedRegistryPackageOwner_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackageOwner();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackageUpdatedRegistryPackagePackageVersion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersion();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease fixture =
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease();

        assertThat(GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
