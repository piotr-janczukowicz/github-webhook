package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCommitMessagePatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCommitMessagePatternType> {

    GitHubWebhookCommitMessagePatternTypeTest() {
        super(
                GitHubWebhookCommitMessagePatternType.class,
                GitHubWebhookCommitMessagePatternType::of,
                GitHubWebhookCommitMessagePatternType::value,
                "unknown-value",
                GitHubWebhookCommitMessagePatternType.UNRECOGNIZED);
    }
}
