package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositorySquashMergeCommitTitleTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositorySquashMergeCommitTitle> {

    GitHubWebhookRepositorySquashMergeCommitTitleTest() {
        super(
                GitHubWebhookRepositorySquashMergeCommitTitle.class,
                GitHubWebhookRepositorySquashMergeCommitTitle::of,
                GitHubWebhookRepositorySquashMergeCommitTitle::value,
                "unknown-value",
                GitHubWebhookRepositorySquashMergeCommitTitle.UNRECOGNIZED);
    }
}
