package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPullRequestReviewCommentSideTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPullRequestReviewCommentSide> {

    GitHubWebhookPullRequestReviewCommentSideTest() {
        super(
                GitHubWebhookPullRequestReviewCommentSide.class,
                GitHubWebhookPullRequestReviewCommentSide::of,
                GitHubWebhookPullRequestReviewCommentSide::value,
                "unknown-value",
                GitHubWebhookPullRequestReviewCommentSide.UNRECOGNIZED);
    }
}
