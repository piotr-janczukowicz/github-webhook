package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCommitAuthorEmailPatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCommitAuthorEmailPatternType> {

    GitHubWebhookCommitAuthorEmailPatternTypeTest() {
        super(
                GitHubWebhookCommitAuthorEmailPatternType.class,
                GitHubWebhookCommitAuthorEmailPatternType::of,
                GitHubWebhookCommitAuthorEmailPatternType::value,
                "unknown-value",
                GitHubWebhookCommitAuthorEmailPatternType.UNRECOGNIZED);
    }
}
