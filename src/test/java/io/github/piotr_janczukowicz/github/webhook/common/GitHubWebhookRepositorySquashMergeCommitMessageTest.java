package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositorySquashMergeCommitMessageTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositorySquashMergeCommitMessage> {

    GitHubWebhookRepositorySquashMergeCommitMessageTest() {
        super(
                GitHubWebhookRepositorySquashMergeCommitMessage.class,
                GitHubWebhookRepositorySquashMergeCommitMessage::of,
                GitHubWebhookRepositorySquashMergeCommitMessage::value,
                "unknown-value",
                GitHubWebhookRepositorySquashMergeCommitMessage.UNRECOGNIZED);
    }
}
