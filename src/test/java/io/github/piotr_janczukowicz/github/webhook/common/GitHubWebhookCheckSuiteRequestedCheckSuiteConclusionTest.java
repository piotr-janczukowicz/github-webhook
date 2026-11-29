package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckSuiteRequestedCheckSuiteConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion> {

    GitHubWebhookCheckSuiteRequestedCheckSuiteConclusionTest() {
        super(
                GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion.class,
                GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion::of,
                GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion::value,
                "unknown-value",
                GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion.UNRECOGNIZED);
    }
}
