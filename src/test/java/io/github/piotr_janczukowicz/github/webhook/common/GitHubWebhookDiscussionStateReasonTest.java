package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDiscussionStateReasonTest extends AbstractOpenStringEnumTest<GitHubWebhookDiscussionStateReason> {

    GitHubWebhookDiscussionStateReasonTest() {
        super(
                GitHubWebhookDiscussionStateReason.class,
                GitHubWebhookDiscussionStateReason::of,
                GitHubWebhookDiscussionStateReason::value,
                "unknown-value",
                GitHubWebhookDiscussionStateReason.UNRECOGNIZED);
    }
}
