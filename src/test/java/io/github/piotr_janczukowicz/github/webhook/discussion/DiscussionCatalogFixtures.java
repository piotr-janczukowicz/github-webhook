package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import java.time.Instant;

final class DiscussionCatalogFixtures {

    private DiscussionCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDiscussionAnsweredAnswer webhookDiscussionAnsweredAnswer() {
        return GitHubWebhookDiscussionAnsweredAnswerBuilder.builder()
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .childCommentCount(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .discussionId(3_000_000_000L)
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .reactions(CommonCatalogFixtures.webhookReactions())
                .repositoryUrl("repository_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookDiscussionAnsweredEvent webhookDiscussionAnsweredEvent() {
        return GitHubWebhookDiscussionAnsweredEventBuilder.builder()
                .answer(webhookDiscussionAnsweredAnswer())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionCategoryChangedChanges webhookDiscussionCategoryChangedChanges() {
        return GitHubWebhookDiscussionCategoryChangedChangesBuilder.builder()
                .category(webhookDiscussionCategoryChangedChangesCategory())
                .build();
    }

    static GitHubWebhookDiscussionCategoryChangedChangesCategory webhookDiscussionCategoryChangedChangesCategory() {
        return GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder.builder()
                .from(CommonCatalogFixtures.webhookDiscussionCategory())
                .build();
    }

    static GitHubWebhookDiscussionCategoryChangedEvent webhookDiscussionCategoryChangedEvent() {
        return GitHubWebhookDiscussionCategoryChangedEventBuilder.builder()
                .changes(webhookDiscussionCategoryChangedChanges())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionClosedEvent webhookDiscussionClosedEvent() {
        return GitHubWebhookDiscussionClosedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionCreatedEvent webhookDiscussionCreatedEvent() {
        return GitHubWebhookDiscussionCreatedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionDeletedEvent webhookDiscussionDeletedEvent() {
        return GitHubWebhookDiscussionDeletedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionEditedEvent webhookDiscussionEditedEvent() {
        return GitHubWebhookDiscussionEditedEventBuilder.builder()
                .changes(CommonCatalogFixtures.webhookIssuesEditedChanges())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionLabeledEvent webhookDiscussionLabeledEvent() {
        return GitHubWebhookDiscussionLabeledEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(CommonCatalogFixtures.webhookPullRequestLabeledLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionLockedEvent webhookDiscussionLockedEvent() {
        return GitHubWebhookDiscussionLockedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionPinnedEvent webhookDiscussionPinnedEvent() {
        return GitHubWebhookDiscussionPinnedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionReopenedEvent webhookDiscussionReopenedEvent() {
        return GitHubWebhookDiscussionReopenedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionTransferredChanges webhookDiscussionTransferredChanges() {
        return GitHubWebhookDiscussionTransferredChangesBuilder.builder()
                .newDiscussion(CommonCatalogFixtures.webhookDiscussion())
                .newRepository(CommonCatalogFixtures.webhookForkRepository())
                .build();
    }

    static GitHubWebhookDiscussionTransferredEvent webhookDiscussionTransferredEvent() {
        return GitHubWebhookDiscussionTransferredEventBuilder.builder()
                .changes(webhookDiscussionTransferredChanges())
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionUnansweredEvent webhookDiscussionUnansweredEvent() {
        return GitHubWebhookDiscussionUnansweredEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .oldAnswer(webhookDiscussionAnsweredAnswer())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionUnlabeledEvent webhookDiscussionUnlabeledEvent() {
        return GitHubWebhookDiscussionUnlabeledEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .label(CommonCatalogFixtures.webhookPullRequestLabeledLabel())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionUnlockedEvent webhookDiscussionUnlockedEvent() {
        return GitHubWebhookDiscussionUnlockedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDiscussionUnpinnedEvent webhookDiscussionUnpinnedEvent() {
        return GitHubWebhookDiscussionUnpinnedEventBuilder.builder()
                .discussion(CommonCatalogFixtures.webhookDiscussion())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
