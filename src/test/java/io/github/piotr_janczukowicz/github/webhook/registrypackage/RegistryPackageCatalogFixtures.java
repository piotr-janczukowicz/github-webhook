package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class RegistryPackageCatalogFixtures {

    private RegistryPackageCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookNugetMetadataValueDetails webhookNugetMetadataValueDetails() {
        return GitHubWebhookNugetMetadataValueDetailsBuilder.builder()
                .url("url")
                .branch("branch")
                .commit("commit")
                .type("type")
                .build();
    }

    static GitHubWebhookRegistryPackagePublishedEvent webhookRegistryPackagePublishedEvent() {
        return GitHubWebhookRegistryPackagePublishedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .registryPackage(webhookRegistryPackagePublishedRegistryPackage())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRegistryPackagePublishedRegistryPackage webhookRegistryPackagePublishedRegistryPackage() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackageBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .ecosystem("ecosystem")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .namespace("namespace")
                .owner(webhookRegistryPackageUpdatedRegistryPackageOwner())
                .packageType("package_type")
                .packageVersion(webhookRegistryPackagePublishedRegistryPackagePackageVersion())
                .registry(webhookRegistryPackagePublishedRegistryPackageRegistry())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersion
            webhookRegistryPackagePublishedRegistryPackagePackageVersion() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder.builder()
                .author(webhookRegistryPackageUpdatedRegistryPackageOwner())
                .body(GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.of("text"))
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
                .npmMetadata(webhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata())
                .nugetMetadata(List.of(webhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata()))
                .packageFiles(List.of(CommonCatalogFixtures.webhookPackagePublishedPackagePackageVersionPackageFile()))
                .packageUrl("package_url")
                .prerelease(true)
                .release(webhookRegistryPackagePublishedRegistryPackagePackageVersionRelease())
                .rubygemsMetadata(List.of(CommonCatalogFixtures.webhookRubyGemsMetadata()))
                .summary("summary")
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .targetOid("target_oid")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .version("version")
                .build();
    }

    static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata
            webhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadata() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNpmMetadataBuilder.builder()
                .name("name")
                .version("version")
                .npmUser("npm_user")
                .author(GitHubWebhookNpmMetadataAuthor.of("text"))
                .bugs(GitHubWebhookNpmMetadataBugs.of("text"))
                .dependencies(Map.of("key", "value"))
                .devDependencies(Map.of("key", "value"))
                .peerDependencies(Map.of("key", "value"))
                .optionalDependencies(Map.of("key", "value"))
                .description("description")
                .dist(GitHubWebhookNpmMetadataDist.of("text"))
                .gitHead("git_head")
                .homepage("homepage")
                .license("license")
                .main("main")
                .repository(GitHubWebhookNpmMetadataRepository.of("text"))
                .scripts(Map.of("key", "value"))
                .id("id")
                .nodeVersion("node_version")
                .npmVersion("npm_version")
                .hasShrinkwrap(true)
                .maintainers(List.of("maintainer"))
                .contributors(List.of("contributor"))
                .engines(Map.of("key", "value"))
                .keywords(List.of("keyword"))
                .files(List.of("file"))
                .bin(Map.of("key", "value"))
                .man(Map.of("key", "value"))
                .directories(GitHubWebhookNpmMetadataDirectories.of("text"))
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

    static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata
            webhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadata() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionNugetMetadataBuilder.builder()
                .id(GitHubWebhookNugetMetadataId.of("text"))
                .name("name")
                .value(GitHubWebhookNugetMetadataValue.of(true))
                .build();
    }

    static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease
            webhookRegistryPackagePublishedRegistryPackagePackageVersionRelease() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionReleaseBuilder.builder()
                .author(CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover())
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

    static GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry
            webhookRegistryPackagePublishedRegistryPackageRegistry() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder.builder()
                .aboutUrl("about_url")
                .name("name")
                .type("type")
                .url("url")
                .vendor("vendor")
                .build();
    }

    static GitHubWebhookRegistryPackageUpdatedEvent webhookRegistryPackageUpdatedEvent() {
        return GitHubWebhookRegistryPackageUpdatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .registryPackage(webhookRegistryPackageUpdatedRegistryPackage())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRegistryPackageUpdatedRegistryPackage webhookRegistryPackageUpdatedRegistryPackage() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .ecosystem("ecosystem")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .namespace("namespace")
                .owner(webhookRegistryPackageUpdatedRegistryPackageOwner())
                .packageType("package_type")
                .packageVersion(webhookRegistryPackageUpdatedRegistryPackagePackageVersion())
                .registry(Map.of("key", "value"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner webhookRegistryPackageUpdatedRegistryPackageOwner() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder.builder()
                .avatarUrl("avatar_url")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type("type")
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersion
            webhookRegistryPackageUpdatedRegistryPackagePackageVersion() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder.builder()
                .author(webhookRegistryPackageUpdatedRegistryPackageOwner())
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
                .packageFiles(List.of(webhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile()))
                .packageUrl("package_url")
                .prerelease(true)
                .release(webhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease())
                .rubygemsMetadata(List.of(CommonCatalogFixtures.webhookRubyGemsMetadata()))
                .summary("summary")
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .targetOid("target_oid")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .version("version")
                .build();
    }

    static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile
            webhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFile() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionPackageFileBuilder.builder()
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

    static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease
            webhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionReleaseBuilder.builder()
                .author(webhookRegistryPackageUpdatedRegistryPackageOwner())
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
}
