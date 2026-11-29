package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPullRequestReviewDismissedReviewStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPullRequestReviewDismissedReviewState> {

    GitHubWebhookPullRequestReviewDismissedReviewStateTest() {
        super(
                GitHubWebhookPullRequestReviewDismissedReviewState.class,
                GitHubWebhookPullRequestReviewDismissedReviewState::of,
                GitHubWebhookPullRequestReviewDismissedReviewState::value,
                "unknown-value",
                GitHubWebhookPullRequestReviewDismissedReviewState.UNRECOGNIZED);
    }
}
