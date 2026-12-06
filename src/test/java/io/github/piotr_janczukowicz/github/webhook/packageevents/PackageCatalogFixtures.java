package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class PackageCatalogFixtures {

    private PackageCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookPackagePublishedEvent webhookPackagePublishedEvent() {
        return GitHubWebhookPackagePublishedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .packageValue(webhookPackagePublishedPackage())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookPackagePublishedPackage webhookPackagePublishedPackage() {
        return GitHubWebhookPackagePublishedPackageBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .ecosystem("ecosystem")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .namespace("namespace")
                .owner(CommonCatalogFixtures.webhookUser())
                .packageType("package_type")
                .packageVersion(webhookPackagePublishedPackagePackageVersion())
                .registry(webhookPackageUpdatedPackageRegistry())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookPackagePublishedPackagePackageVersion webhookPackagePublishedPackagePackageVersion() {
        return GitHubWebhookPackagePublishedPackagePackageVersionBuilder.builder()
                .author(CommonCatalogFixtures.webhookUser())
                .body(GitHubWebhookPackagePublishedPackagePackageVersionBody.of("text"))
                .bodyHtml("body_html")
                .containerMetadata(CommonCatalogFixtures.webhookPackageVersionContainerMetadata())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .dockerMetadata(
                        List.of(CommonCatalogFixtures.webhookPackageUpdatedPackagePackageVersionDockerMetadata()))
                .draft(true)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .installationCommand("installation_command")
                .manifest("manifest")
                .metadata(List.of(Map.of("key", "value")))
                .name("name")
                .npmMetadata(webhookPackagePublishedPackagePackageVersionNpmMetadata())
                .nugetMetadata(List.of(webhookPackagePublishedPackagePackageVersionNugetMetadata()))
                .packageFiles(List.of(CommonCatalogFixtures.webhookPackagePublishedPackagePackageVersionPackageFile()))
                .packageUrl("package_url")
                .prerelease(true)
                .release(webhookPackagePublishedPackagePackageVersionRelease())
                .rubygemsMetadata(List.of(CommonCatalogFixtures.webhookRubyGemsMetadata()))
                .sourceUrl("source_url")
                .summary("summary")
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .targetOid("target_oid")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .version("version")
                .build();
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadata
            webhookPackagePublishedPackagePackageVersionNpmMetadata() {
        return GitHubWebhookPackagePublishedPackagePackageVersionNpmMetadataBuilder.builder()
                .name("name")
                .version("version")
                .npmUser("npm_user")
                .author(Map.of("key", "value"))
                .bugs(Map.of("key", "value"))
                .dependencies(Map.of("key", "value"))
                .devDependencies(Map.of("key", "value"))
                .peerDependencies(Map.of("key", "value"))
                .optionalDependencies(Map.of("key", "value"))
                .description("description")
                .dist(Map.of("key", "value"))
                .gitHead("git_head")
                .homepage("homepage")
                .license("license")
                .main("main")
                .repository(Map.of("key", "value"))
                .scripts(Map.of("key", "value"))
                .id("id")
                .nodeVersion("node_version")
                .npmVersion("npm_version")
                .hasShrinkwrap(true)
                .maintainers(List.of(Map.of("key", "value")))
                .contributors(List.of(Map.of("key", "value")))
                .engines(Map.of("key", "value"))
                .keywords(List.of("keyword"))
                .files(List.of("file"))
                .bin(Map.of("key", "value"))
                .man(Map.of("key", "value"))
                .directories(Map.of("key", "value"))
                .os(List.of("os"))
                .cpu(List.of("cpu"))
                .readme("readme")
                .installationCommand("installation_command")
                .releaseId(3_000_000_000L)
                .commitOid("commit_oid")
                .publishedViaActions(true)
                .deletedById(3_000_000_000L)
                .build();
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadata
            webhookPackagePublishedPackagePackageVersionNugetMetadata() {
        return GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataBuilder.builder()
                .id(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.of(2L))
                .name("name")
                .value(GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.of(true))
                .build();
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails
            webhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails() {
        return GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetailsBuilder.builder()
                .url("url")
                .branch("branch")
                .commit("commit")
                .type("type")
                .build();
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionRelease
            webhookPackagePublishedPackagePackageVersionRelease() {
        return GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder.builder()
                .author(CommonCatalogFixtures.webhookUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .prerelease(true)
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .url("url")
                .build();
    }

    static GitHubWebhookPackageUpdatedEvent webhookPackageUpdatedEvent() {
        return GitHubWebhookPackageUpdatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .packageValue(webhookPackageUpdatedPackage())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookPackageUpdatedPackage webhookPackageUpdatedPackage() {
        return GitHubWebhookPackageUpdatedPackageBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .ecosystem("ecosystem")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .namespace("namespace")
                .owner(CommonCatalogFixtures.webhookUser())
                .packageType("package_type")
                .packageVersion(webhookPackageUpdatedPackagePackageVersion())
                .registry(webhookPackageUpdatedPackageRegistry())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookPackageUpdatedPackagePackageVersion webhookPackageUpdatedPackagePackageVersion() {
        return GitHubWebhookPackageUpdatedPackagePackageVersionBuilder.builder()
                .author(CommonCatalogFixtures.webhookUser())
                .body("body")
                .bodyHtml("body_html")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .dockerMetadata(
                        List.of(CommonCatalogFixtures.webhookPackageUpdatedPackagePackageVersionDockerMetadata()))
                .draft(true)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .installationCommand("installation_command")
                .manifest("manifest")
                .metadata(List.of(Map.of("key", "value")))
                .name("name")
                .packageFiles(List.of(webhookPackageUpdatedPackagePackageVersionPackageFile()))
                .packageUrl("package_url")
                .prerelease(true)
                .release(webhookPackageUpdatedPackagePackageVersionRelease())
                .rubygemsMetadata(List.of(CommonCatalogFixtures.webhookRubyGemsMetadata()))
                .sourceUrl("source_url")
                .summary("summary")
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .targetOid("target_oid")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .version("version")
                .build();
    }

    static GitHubWebhookPackageUpdatedPackagePackageVersionPackageFile
            webhookPackageUpdatedPackagePackageVersionPackageFile() {
        return GitHubWebhookPackageUpdatedPackagePackageVersionPackageFileBuilder.builder()
                .contentType("content_type")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .downloadUrl("download_url")
                .id(3_000_000_000L)
                .md5("md5")
                .name("name")
                .sha1("sha1")
                .sha256("sha256")
                .size(3_000_000_000L)
                .state("state")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookPackageUpdatedPackagePackageVersionRelease webhookPackageUpdatedPackagePackageVersionRelease() {
        return GitHubWebhookPackageUpdatedPackagePackageVersionReleaseBuilder.builder()
                .author(CommonCatalogFixtures.webhookUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .prerelease(true)
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .url("url")
                .build();
    }

    static GitHubWebhookPackageUpdatedPackageRegistry webhookPackageUpdatedPackageRegistry() {
        return GitHubWebhookPackageUpdatedPackageRegistryBuilder.builder()
                .aboutUrl("about_url")
                .name("name")
                .type("type")
                .url("url")
                .vendor("vendor")
                .build();
    }
}
