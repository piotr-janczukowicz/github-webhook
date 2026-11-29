package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckSuiteCompletedCheckSuiteConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion> {

    GitHubWebhookCheckSuiteCompletedCheckSuiteConclusionTest() {
        super(
                GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion.class,
                GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion::of,
                GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion::value,
                "unknown-value",
                GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion.UNRECOGNIZED);
    }
}
