package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryMergeCommitTitleTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryMergeCommitTitle> {

    GitHubWebhookRepositoryMergeCommitTitleTest() {
        super(
                GitHubWebhookRepositoryMergeCommitTitle.class,
                GitHubWebhookRepositoryMergeCommitTitle::of,
                GitHubWebhookRepositoryMergeCommitTitle::value,
                "unknown-value",
                GitHubWebhookRepositoryMergeCommitTitle.UNRECOGNIZED);
    }
}
