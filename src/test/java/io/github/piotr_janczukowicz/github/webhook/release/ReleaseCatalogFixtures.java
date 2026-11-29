package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class ReleaseCatalogFixtures {

    private ReleaseCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookRelease webhookRelease() {
        return GitHubWebhookReleaseBuilder.builder()
                .assets(List.of(webhookReleaseAsset()))
                .assetsUrl("assets_url")
                .author(CommonCatalogFixtures.webhookUser())
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .discussionUrl("discussion_url")
                .draft(true)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .immutable(true)
                .name("name")
                .nodeId("node_id")
                .prerelease(true)
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .reactions(CommonCatalogFixtures.webhookReactions())
                .tagName("tag_name")
                .tarballUrl("tarball_url")
                .targetCommitish("target_commitish")
                .uploadUrl("upload_url")
                .url("url")
                .zipballUrl("zipball_url")
                .build();
    }

    static GitHubWebhookReleaseAsset webhookReleaseAsset() {
        return GitHubWebhookReleaseAssetBuilder.builder()
                .browserDownloadUrl("browser_download_url")
                .contentType("content_type")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .downloadCount(3_000_000_000L)
                .id(3_000_000_000L)
                .label("label")
                .name("name")
                .nodeId("node_id")
                .size(3_000_000_000L)
                .digest("digest")
                .state(GitHubWebhookReleaseAssetState.UPLOADED)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .uploader(CommonCatalogFixtures.webhookUserWithoutViewType())
                .url("url")
                .build();
    }

    static GitHubWebhookReleaseCreatedEvent webhookReleaseCreatedEvent() {
        return GitHubWebhookReleaseCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookReleaseDeletedEvent webhookReleaseDeletedEvent() {
        return GitHubWebhookReleaseDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookReleaseEditedChanges webhookReleaseEditedChanges() {
        return GitHubWebhookReleaseEditedChangesBuilder.builder()
                .body(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .name(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .tagName(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .makeLatest(webhookReleaseEditedChangesMakeLatest())
                .build();
    }

    static GitHubWebhookReleaseEditedChangesMakeLatest webhookReleaseEditedChangesMakeLatest() {
        return GitHubWebhookReleaseEditedChangesMakeLatestBuilder.builder()
                .to(true)
                .build();
    }

    static GitHubWebhookReleaseEditedEvent webhookReleaseEditedEvent() {
        return GitHubWebhookReleaseEditedEventBuilder.builder()
                .changes(webhookReleaseEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookReleasePrereleasedEvent webhookReleasePrereleasedEvent() {
        return GitHubWebhookReleasePrereleasedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookReleasePublishedEvent webhookReleasePublishedEvent() {
        return GitHubWebhookReleasePublishedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookReleaseReleasedEvent webhookReleaseReleasedEvent() {
        return GitHubWebhookReleaseReleasedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookReleaseUnpublishedEvent webhookReleaseUnpublishedEvent() {
        return GitHubWebhookReleaseUnpublishedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .release(webhookRelease())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
