package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeQualityParametersSeverityTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeQualityParametersSeverity> {

    GitHubWebhookCodeQualityParametersSeverityTest() {
        super(
                GitHubWebhookCodeQualityParametersSeverity.class,
                GitHubWebhookCodeQualityParametersSeverity::of,
                GitHubWebhookCodeQualityParametersSeverity::value,
                "unknown-value",
                GitHubWebhookCodeQualityParametersSeverity.UNRECOGNIZED);
    }
}
