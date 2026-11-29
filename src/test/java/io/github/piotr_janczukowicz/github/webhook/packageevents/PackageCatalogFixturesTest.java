package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PackageCatalogFixturesTest {

    @Test
    void webhookPackagePublishedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedEvent fixture = PackageCatalogFixtures.webhookPackagePublishedEvent();

        assertThat(GitHubWebhookPackagePublishedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackage fixture = PackageCatalogFixtures.webhookPackagePublishedPackage();

        assertThat(GitHubWebhookPackagePublishedPackageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackagePackageVersion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackagePackageVersion fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersion();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackagePackageVersionNpmMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionNpmMetadata();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackagePackageVersionNugetMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionNugetMetadata();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackagePackageVersionRelease_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackagePackageVersionRelease fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionRelease();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedEvent fixture = PackageCatalogFixtures.webhookPackageUpdatedEvent();

        assertThat(GitHubWebhookPackageUpdatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedPackage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedPackage fixture = PackageCatalogFixtures.webhookPackageUpdatedPackage();

        assertThat(GitHubWebhookPackageUpdatedPackageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedPackagePackageVersion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedPackagePackageVersion fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackagePackageVersion();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedPackagePackageVersionPackageFile_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackagePackageVersionPackageFile();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedPackagePackageVersionRelease_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedPackagePackageVersionRelease fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackagePackageVersionRelease();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedPackageRegistry_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedPackageRegistry fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackageRegistry();

        assertThat(GitHubWebhookPackageUpdatedPackageRegistryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
