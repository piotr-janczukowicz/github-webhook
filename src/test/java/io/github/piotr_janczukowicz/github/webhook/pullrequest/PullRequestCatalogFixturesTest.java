package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestCatalogFixturesTest {

    @Test
    void webhookPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequest fixture = PullRequestCatalogFixtures.webhookPullRequest();

        assertThat(GitHubWebhookPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAssignedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAssignedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestAssignedEvent();

        assertThat(GitHubWebhookPullRequestAssignedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAssignedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAssignedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestAssignedPullRequest();

        assertThat(GitHubWebhookPullRequestAssignedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAutoMergeDisabledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAutoMergeDisabledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeDisabledEvent();

        assertThat(GitHubWebhookPullRequestAutoMergeDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAutoMergeDisabledPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAutoMergeDisabledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeDisabledPullRequest();

        assertThat(GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAutoMergeEnabledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAutoMergeEnabledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeEnabledEvent();

        assertThat(GitHubWebhookPullRequestAutoMergeEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAutoMergeEnabledPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAutoMergeEnabledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeEnabledPullRequest();

        assertThat(GitHubWebhookPullRequestAutoMergeEnabledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestClosedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestClosedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestClosedEvent();

        assertThat(GitHubWebhookPullRequestClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestConvertedToDraftEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestConvertedToDraftEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestConvertedToDraftEvent();

        assertThat(GitHubWebhookPullRequestConvertedToDraftEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestDemilestonedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestDemilestonedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestDemilestonedEvent();

        assertThat(GitHubWebhookPullRequestDemilestonedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestDequeuedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestDequeuedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedEvent();

        assertThat(GitHubWebhookPullRequestDequeuedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestDequeuedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestDequeuedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedPullRequest();

        assertThat(GitHubWebhookPullRequestDequeuedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestDequeuedPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestDequeuedPullRequestBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedPullRequestBase();

        assertThat(GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestDequeuedPullRequestBaseRepo_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestDequeuedPullRequestBaseRepo fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedPullRequestBaseRepo();

        assertThat(GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestEditedChanges fixture =
                PullRequestCatalogFixtures.webhookPullRequestEditedChanges();

        assertThat(GitHubWebhookPullRequestEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestEditedChangesBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestEditedChangesBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestEditedChangesBase();

        assertThat(GitHubWebhookPullRequestEditedChangesBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestEditedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestEditedEvent();

        assertThat(GitHubWebhookPullRequestEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestEnqueuedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestEnqueuedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestEnqueuedEvent();

        assertThat(GitHubWebhookPullRequestEnqueuedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLabeledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLabeledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestLabeledEvent();

        assertThat(GitHubWebhookPullRequestLabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLabeledPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLabeledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestLabeledPullRequest();

        assertThat(GitHubWebhookPullRequestLabeledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestLockedEvent();

        assertThat(GitHubWebhookPullRequestLockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequest();

        assertThat(GitHubWebhookPullRequestLockedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedPullRequestBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestBase();

        assertThat(GitHubWebhookPullRequestLockedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedPullRequestBaseRepo_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedPullRequestBaseRepo fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestBaseRepo();

        assertThat(GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedPullRequestHead fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestHead();

        assertThat(GitHubWebhookPullRequestLockedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedPullRequestMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedPullRequestMilestone fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestMilestone();

        assertThat(GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestMilestonedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestMilestonedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestMilestonedEvent();

        assertThat(GitHubWebhookPullRequestMilestonedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestMilestonedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestMilestonedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestMilestonedPullRequest();

        assertThat(GitHubWebhookPullRequestMilestonedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestOpenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestOpenedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestOpenedEvent();

        assertThat(GitHubWebhookPullRequestOpenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReadyForReviewEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReadyForReviewEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReadyForReviewEvent();

        assertThat(GitHubWebhookPullRequestReadyForReviewEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReopenedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReopenedEvent();

        assertThat(GitHubWebhookPullRequestReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestRemovedRequestedReviewerEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedReviewerEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestRemovedRequestedTeamEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedTeamEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestRemovedRequestedTeamPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedTeamPullRequest();

        assertThat(GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestedRequestedReviewerEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedReviewerEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestedRequestedReviewerPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedReviewerPullRequest();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestedRequestedTeamEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedTeamEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewRequestedRequestedTeamPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewRequestedRequestedTeamPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedTeamPullRequest();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedTeamPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestStackedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestStackedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestStackedEvent();

        assertThat(GitHubWebhookPullRequestStackedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestStackedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestStackedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestStackedPullRequest();

        assertThat(GitHubWebhookPullRequestStackedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestSynchronizeEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestSynchronizeEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestSynchronizeEvent();

        assertThat(GitHubWebhookPullRequestSynchronizeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestSynchronizePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestSynchronizePullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestSynchronizePullRequest();

        assertThat(GitHubWebhookPullRequestSynchronizePullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnassignedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnassignedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnassignedEvent();

        assertThat(GitHubWebhookPullRequestUnassignedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnassignedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnassignedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnassignedPullRequest();

        assertThat(GitHubWebhookPullRequestUnassignedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnassignedPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnassignedPullRequestBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnassignedPullRequestBase();

        assertThat(GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnlabeledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnlabeledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlabeledEvent();

        assertThat(GitHubWebhookPullRequestUnlabeledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnlabeledPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnlabeledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlabeledPullRequest();

        assertThat(GitHubWebhookPullRequestUnlabeledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnlockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnlockedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedEvent();

        assertThat(GitHubWebhookPullRequestUnlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnlockedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnlockedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedPullRequest();

        assertThat(GitHubWebhookPullRequestUnlockedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnlockedPullRequestAutoMerge_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnlockedPullRequestAutoMerge fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedPullRequestAutoMerge();

        assertThat(GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestUnlockedPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestUnlockedPullRequestHead fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedPullRequestHead();

        assertThat(GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
