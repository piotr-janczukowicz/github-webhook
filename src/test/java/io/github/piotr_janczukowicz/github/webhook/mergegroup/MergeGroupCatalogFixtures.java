package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.OffsetDateTime;

final class MergeGroupCatalogFixtures {

    private MergeGroupCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookMergeGroup webhookMergeGroup() {
        return GitHubWebhookMergeGroupBuilder.builder()
                .headSha("head_sha")
                .headRef("head_ref")
                .baseSha("base_sha")
                .baseRef("base_ref")
                .headCommit(webhookSimpleCommit())
                .build();
    }

    static GitHubWebhookMergeGroupChecksRequestedEvent webhookMergeGroupChecksRequestedEvent() {
        return GitHubWebhookMergeGroupChecksRequestedEventBuilder.builder()
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .mergeGroup(webhookMergeGroup())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookMergeGroupDestroyedEvent webhookMergeGroupDestroyedEvent() {
        return GitHubWebhookMergeGroupDestroyedEventBuilder.builder()
                .reason(GitHubWebhookMergeGroupDestroyedReason.MERGED)
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .mergeGroup(webhookMergeGroup())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSimpleCommit webhookSimpleCommit() {
        return GitHubWebhookSimpleCommitBuilder.builder()
                .id("7638417db6d59f3c431d3e1f261cc637155684cd")
                .treeId("tree_id")
                .message("Fix #42")
                .timestamp(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .author(webhookSimpleCommitAuthor())
                .committer(webhookSimpleCommitAuthor())
                .build();
    }

    static GitHubWebhookSimpleCommitAuthor webhookSimpleCommitAuthor() {
        return GitHubWebhookSimpleCommitAuthorBuilder.builder()
                .name("Monalisa Octocat")
                .email("monalisa.octocat@example.com")
                .build();
    }
}
