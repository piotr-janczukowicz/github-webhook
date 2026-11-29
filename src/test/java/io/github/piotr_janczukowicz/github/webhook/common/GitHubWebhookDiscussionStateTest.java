package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDiscussionStateTest extends AbstractOpenStringEnumTest<GitHubWebhookDiscussionState> {

    GitHubWebhookDiscussionStateTest() {
        super(
                GitHubWebhookDiscussionState.class,
                GitHubWebhookDiscussionState::of,
                GitHubWebhookDiscussionState::value,
                "unknown-value",
                GitHubWebhookDiscussionState.UNRECOGNIZED);
    }
}
