package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCommitterEmailPatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCommitterEmailPatternType> {

    GitHubWebhookCommitterEmailPatternTypeTest() {
        super(
                GitHubWebhookCommitterEmailPatternType.class,
                GitHubWebhookCommitterEmailPatternType::of,
                GitHubWebhookCommitterEmailPatternType::value,
                "unknown-value",
                GitHubWebhookCommitterEmailPatternType.UNRECOGNIZED);
    }
}
