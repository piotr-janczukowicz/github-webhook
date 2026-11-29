package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookTagNamePatternParametersOperatorTest
        extends AbstractOpenStringEnumTest<GitHubWebhookTagNamePatternParametersOperator> {

    GitHubWebhookTagNamePatternParametersOperatorTest() {
        super(
                GitHubWebhookTagNamePatternParametersOperator.class,
                GitHubWebhookTagNamePatternParametersOperator::of,
                GitHubWebhookTagNamePatternParametersOperator::value,
                "unknown-value",
                GitHubWebhookTagNamePatternParametersOperator.UNRECOGNIZED);
    }
}
