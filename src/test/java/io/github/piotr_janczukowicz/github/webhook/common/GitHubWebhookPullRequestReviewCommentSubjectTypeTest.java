package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPullRequestReviewCommentSubjectTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPullRequestReviewCommentSubjectType> {

    GitHubWebhookPullRequestReviewCommentSubjectTypeTest() {
        super(
                GitHubWebhookPullRequestReviewCommentSubjectType.class,
                GitHubWebhookPullRequestReviewCommentSubjectType::of,
                GitHubWebhookPullRequestReviewCommentSubjectType::value,
                "unknown-value",
                GitHubWebhookPullRequestReviewCommentSubjectType.UNRECOGNIZED);
    }
}
