package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryMergeCommitMessageTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryMergeCommitMessage> {

    GitHubWebhookRepositoryMergeCommitMessageTest() {
        super(
                GitHubWebhookRepositoryMergeCommitMessage.class,
                GitHubWebhookRepositoryMergeCommitMessage::of,
                GitHubWebhookRepositoryMergeCommitMessage::value,
                "unknown-value",
                GitHubWebhookRepositoryMergeCommitMessage.UNRECOGNIZED);
    }
}
