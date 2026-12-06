package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestIsCopied() {
        final GitHubWebhookPullRequest fixture = PullRequestCatalogFixtures.webhookPullRequest();

        assertThat(GitHubWebhookPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAssignedEventIsCopied() {
        final GitHubWebhookPullRequestAssignedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestAssignedEvent();

        assertThat(GitHubWebhookPullRequestAssignedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAssignedPullRequestIsCopied() {
        final GitHubWebhookPullRequestAssignedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestAssignedPullRequest();

        assertThat(GitHubWebhookPullRequestAssignedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAutoMergeDisabledEventIsCopied() {
        final GitHubWebhookPullRequestAutoMergeDisabledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeDisabledEvent();

        assertThat(GitHubWebhookPullRequestAutoMergeDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAutoMergeDisabledPullRequestIsCopied() {
        final GitHubWebhookPullRequestAutoMergeDisabledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeDisabledPullRequest();

        assertThat(GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAutoMergeEnabledEventIsCopied() {
        final GitHubWebhookPullRequestAutoMergeEnabledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeEnabledEvent();

        assertThat(GitHubWebhookPullRequestAutoMergeEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAutoMergeEnabledPullRequestIsCopied() {
        final GitHubWebhookPullRequestAutoMergeEnabledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestAutoMergeEnabledPullRequest();

        assertThat(GitHubWebhookPullRequestAutoMergeEnabledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestClosedEventIsCopied() {
        final GitHubWebhookPullRequestClosedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestClosedEvent();

        assertThat(GitHubWebhookPullRequestClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestConvertedToDraftEventIsCopied() {
        final GitHubWebhookPullRequestConvertedToDraftEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestConvertedToDraftEvent();

        assertThat(GitHubWebhookPullRequestConvertedToDraftEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestDemilestonedEventIsCopied() {
        final GitHubWebhookPullRequestDemilestonedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestDemilestonedEvent();

        assertThat(GitHubWebhookPullRequestDemilestonedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestDequeuedEventIsCopied() {
        final GitHubWebhookPullRequestDequeuedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedEvent();

        assertThat(GitHubWebhookPullRequestDequeuedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestDequeuedPullRequestIsCopied() {
        final GitHubWebhookPullRequestDequeuedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedPullRequest();

        assertThat(GitHubWebhookPullRequestDequeuedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestDequeuedPullRequestBaseIsCopied() {
        final GitHubWebhookPullRequestDequeuedPullRequestBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedPullRequestBase();

        assertThat(GitHubWebhookPullRequestDequeuedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestDequeuedPullRequestBaseRepoIsCopied() {
        final GitHubWebhookPullRequestDequeuedPullRequestBaseRepo fixture =
                PullRequestCatalogFixtures.webhookPullRequestDequeuedPullRequestBaseRepo();

        assertThat(GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestEditedChangesIsCopied() {
        final GitHubWebhookPullRequestEditedChanges fixture =
                PullRequestCatalogFixtures.webhookPullRequestEditedChanges();

        assertThat(GitHubWebhookPullRequestEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestEditedChangesBaseIsCopied() {
        final GitHubWebhookPullRequestEditedChangesBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestEditedChangesBase();

        assertThat(GitHubWebhookPullRequestEditedChangesBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestEditedEventIsCopied() {
        final GitHubWebhookPullRequestEditedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestEditedEvent();

        assertThat(GitHubWebhookPullRequestEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestEnqueuedEventIsCopied() {
        final GitHubWebhookPullRequestEnqueuedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestEnqueuedEvent();

        assertThat(GitHubWebhookPullRequestEnqueuedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLabeledEventIsCopied() {
        final GitHubWebhookPullRequestLabeledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestLabeledEvent();

        assertThat(GitHubWebhookPullRequestLabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLabeledPullRequestIsCopied() {
        final GitHubWebhookPullRequestLabeledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestLabeledPullRequest();

        assertThat(GitHubWebhookPullRequestLabeledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedEventIsCopied() {
        final GitHubWebhookPullRequestLockedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestLockedEvent();

        assertThat(GitHubWebhookPullRequestLockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedPullRequestIsCopied() {
        final GitHubWebhookPullRequestLockedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequest();

        assertThat(GitHubWebhookPullRequestLockedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedPullRequestBaseIsCopied() {
        final GitHubWebhookPullRequestLockedPullRequestBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestBase();

        assertThat(GitHubWebhookPullRequestLockedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedPullRequestBaseRepoIsCopied() {
        final GitHubWebhookPullRequestLockedPullRequestBaseRepo fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestBaseRepo();

        assertThat(GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedPullRequestHeadIsCopied() {
        final GitHubWebhookPullRequestLockedPullRequestHead fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestHead();

        assertThat(GitHubWebhookPullRequestLockedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedPullRequestMilestoneIsCopied() {
        final GitHubWebhookPullRequestLockedPullRequestMilestone fixture =
                PullRequestCatalogFixtures.webhookPullRequestLockedPullRequestMilestone();

        assertThat(GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestMilestonedEventIsCopied() {
        final GitHubWebhookPullRequestMilestonedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestMilestonedEvent();

        assertThat(GitHubWebhookPullRequestMilestonedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestMilestonedPullRequestIsCopied() {
        final GitHubWebhookPullRequestMilestonedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestMilestonedPullRequest();

        assertThat(GitHubWebhookPullRequestMilestonedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestOpenedEventIsCopied() {
        final GitHubWebhookPullRequestOpenedEvent fixture = PullRequestCatalogFixtures.webhookPullRequestOpenedEvent();

        assertThat(GitHubWebhookPullRequestOpenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReadyForReviewEventIsCopied() {
        final GitHubWebhookPullRequestReadyForReviewEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReadyForReviewEvent();

        assertThat(GitHubWebhookPullRequestReadyForReviewEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReopenedEventIsCopied() {
        final GitHubWebhookPullRequestReopenedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReopenedEvent();

        assertThat(GitHubWebhookPullRequestReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestRemovedRequestedReviewerEventIsCopied() {
        final GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedReviewerEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestRemovedRequestedTeamEventIsCopied() {
        final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedTeamEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedTeamPullRequest();

        assertThat(GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestedRequestedReviewerEventIsCopied() {
        final GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedReviewerEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestedRequestedReviewerPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedReviewerPullRequest();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestedRequestedTeamEventIsCopied() {
        final GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedTeamEvent();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewRequestedRequestedTeamPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewRequestedRequestedTeamPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestedRequestedTeamPullRequest();

        assertThat(GitHubWebhookPullRequestReviewRequestedRequestedTeamPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestStackedEventIsCopied() {
        final GitHubWebhookPullRequestStackedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestStackedEvent();

        assertThat(GitHubWebhookPullRequestStackedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestStackedPullRequestIsCopied() {
        final GitHubWebhookPullRequestStackedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestStackedPullRequest();

        assertThat(GitHubWebhookPullRequestStackedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestSynchronizeEventIsCopied() {
        final GitHubWebhookPullRequestSynchronizeEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestSynchronizeEvent();

        assertThat(GitHubWebhookPullRequestSynchronizeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestSynchronizePullRequestIsCopied() {
        final GitHubWebhookPullRequestSynchronizePullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestSynchronizePullRequest();

        assertThat(GitHubWebhookPullRequestSynchronizePullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnassignedEventIsCopied() {
        final GitHubWebhookPullRequestUnassignedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnassignedEvent();

        assertThat(GitHubWebhookPullRequestUnassignedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnassignedPullRequestIsCopied() {
        final GitHubWebhookPullRequestUnassignedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnassignedPullRequest();

        assertThat(GitHubWebhookPullRequestUnassignedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnassignedPullRequestBaseIsCopied() {
        final GitHubWebhookPullRequestUnassignedPullRequestBase fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnassignedPullRequestBase();

        assertThat(GitHubWebhookPullRequestUnassignedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnlabeledEventIsCopied() {
        final GitHubWebhookPullRequestUnlabeledEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlabeledEvent();

        assertThat(GitHubWebhookPullRequestUnlabeledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnlabeledPullRequestIsCopied() {
        final GitHubWebhookPullRequestUnlabeledPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlabeledPullRequest();

        assertThat(GitHubWebhookPullRequestUnlabeledPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnlockedEventIsCopied() {
        final GitHubWebhookPullRequestUnlockedEvent fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedEvent();

        assertThat(GitHubWebhookPullRequestUnlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnlockedPullRequestIsCopied() {
        final GitHubWebhookPullRequestUnlockedPullRequest fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedPullRequest();

        assertThat(GitHubWebhookPullRequestUnlockedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnlockedPullRequestAutoMergeIsCopied() {
        final GitHubWebhookPullRequestUnlockedPullRequestAutoMerge fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedPullRequestAutoMerge();

        assertThat(GitHubWebhookPullRequestUnlockedPullRequestAutoMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestUnlockedPullRequestHeadIsCopied() {
        final GitHubWebhookPullRequestUnlockedPullRequestHead fixture =
                PullRequestCatalogFixtures.webhookPullRequestUnlockedPullRequestHead();

        assertThat(GitHubWebhookPullRequestUnlockedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
