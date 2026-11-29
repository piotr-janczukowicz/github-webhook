package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPullRequestDequeuedReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPullRequestDequeuedReason> {

    GitHubWebhookPullRequestDequeuedReasonTest() {
        super(
                GitHubWebhookPullRequestDequeuedReason.class,
                GitHubWebhookPullRequestDequeuedReason::of,
                GitHubWebhookPullRequestDequeuedReason::value,
                "unknown-value",
                GitHubWebhookPullRequestDequeuedReason.UNRECOGNIZED);
    }
}
