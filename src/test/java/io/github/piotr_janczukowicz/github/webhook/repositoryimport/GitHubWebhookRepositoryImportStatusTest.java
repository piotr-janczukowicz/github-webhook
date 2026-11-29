package io.github.piotr_janczukowicz.github.webhook.repositoryimport;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryImportStatusTest extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryImportStatus> {

    GitHubWebhookRepositoryImportStatusTest() {
        super(
                GitHubWebhookRepositoryImportStatus.class,
                GitHubWebhookRepositoryImportStatus::of,
                GitHubWebhookRepositoryImportStatus::value,
                "unknown-value",
                GitHubWebhookRepositoryImportStatus.UNRECOGNIZED);
    }
}
