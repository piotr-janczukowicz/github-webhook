package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import java.time.Instant;

final class DiscussionCommentCatalogFixtures {

    private DiscussionCommentCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDiscussionCommentCreatedEvent webhookDiscussionCommentCreatedEvent() {
        return GitHubWebhookDiscussionCommentCreatedEventBuilder.builder()
                .comment(webhookDiscussionCommentEditedComment())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionCommentDeletedEvent webhookDiscussionCommentDeletedEvent() {
        return GitHubWebhookDiscussionCommentDeletedEventBuilder.builder()
                .comment(webhookDiscussionCommentEditedComment())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionCommentEditedChanges webhookDiscussionCommentEditedChanges() {
        return GitHubWebhookDiscussionCommentEditedChangesBuilder.builder()
                .body(CommonCatalogFixtures.webhookIssuesEditedChangesBody())
                .build();
    }

    static GitHubWebhookDiscussionCommentEditedComment webhookDiscussionCommentEditedComment() {
        return GitHubWebhookDiscussionCommentEditedCommentBuilder.builder()
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .childCommentCount(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .discussionId(3_000_000_000L)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .parentId(3_000_000_000L)
                .reactions(CommonCatalogFixtures.webhookReactions())
                .repositoryUrl("repository_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookDiscussionCommentEditedEvent webhookDiscussionCommentEditedEvent() {
        return GitHubWebhookDiscussionCommentEditedEventBuilder.builder()
                .changes(webhookDiscussionCommentEditedChanges())
                .comment(webhookDiscussionCommentEditedComment())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
