package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookTagNamePatternTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookTagNamePatternType> {

    GitHubWebhookTagNamePatternTypeTest() {
        super(
                GitHubWebhookTagNamePatternType.class,
                GitHubWebhookTagNamePatternType::of,
                GitHubWebhookTagNamePatternType::value,
                "unknown-value",
                GitHubWebhookTagNamePatternType.UNRECOGNIZED);
    }
}
