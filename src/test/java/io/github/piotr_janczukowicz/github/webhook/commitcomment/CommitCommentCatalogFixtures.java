package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import java.time.Instant;

final class CommitCommentCatalogFixtures {

    private CommitCommentCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCommitCommentCreatedComment webhookCommitCommentCreatedComment() {
        return GitHubWebhookCommitCommentCreatedCommentBuilder.builder()
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .commitId("commit_id")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .line(1)
                .nodeId("node_id")
                .path("path")
                .position(1)
                .reactions(CommonCatalogFixtures.webhookReactions())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookCommitCommentCreatedEvent webhookCommitCommentCreatedEvent() {
        return GitHubWebhookCommitCommentCreatedEventBuilder.builder()
                .comment(webhookCommitCommentCreatedComment())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
