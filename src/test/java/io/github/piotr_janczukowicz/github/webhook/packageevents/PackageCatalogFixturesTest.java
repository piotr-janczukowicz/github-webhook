package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PackageCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedEventIsCopied() {
        final GitHubWebhookPackagePublishedEvent fixture = PackageCatalogFixtures.webhookPackagePublishedEvent();

        assertThat(GitHubWebhookPackagePublishedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackageIsCopied() {
        final GitHubWebhookPackagePublishedPackage fixture = PackageCatalogFixtures.webhookPackagePublishedPackage();

        assertThat(GitHubWebhookPackagePublishedPackageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackagePackageVersionIsCopied() {
        final GitHubWebhookPackagePublishedPackagePackageVersion fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersion();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackagePackageVersionNpmMetadataIsCopied() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionNpmMetadata();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackagePackageVersionNugetMetadataIsCopied() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionNugetMetadata();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsIsCopied() {
        final GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackagePackageVersionReleaseIsCopied() {
        final GitHubWebhookPackagePublishedPackagePackageVersionRelease fixture =
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionRelease();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedEventIsCopied() {
        final GitHubWebhookPackageUpdatedEvent fixture = PackageCatalogFixtures.webhookPackageUpdatedEvent();

        assertThat(GitHubWebhookPackageUpdatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedPackageIsCopied() {
        final GitHubWebhookPackageUpdatedPackage fixture = PackageCatalogFixtures.webhookPackageUpdatedPackage();

        assertThat(GitHubWebhookPackageUpdatedPackageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedPackagePackageVersionIsCopied() {
        final GitHubWebhookPackageUpdatedPackagePackageVersion fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackagePackageVersion();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedPackagePackageVersionPackageFileIsCopied() {
        final GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackagePackageVersionPackageFile();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedPackagePackageVersionReleaseIsCopied() {
        final GitHubWebhookPackageUpdatedPackagePackageVersionRelease fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackagePackageVersionRelease();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedPackageRegistryIsCopied() {
        final GitHubWebhookPackageUpdatedPackageRegistry fixture =
                PackageCatalogFixtures.webhookPackageUpdatedPackageRegistry();

        assertThat(GitHubWebhookPackageUpdatedPackageRegistryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
