package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckRunCheckSuiteConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckRunCheckSuiteConclusion> {

    GitHubWebhookCheckRunCheckSuiteConclusionTest() {
        super(
                GitHubWebhookCheckRunCheckSuiteConclusion.class,
                GitHubWebhookCheckRunCheckSuiteConclusion::of,
                GitHubWebhookCheckRunCheckSuiteConclusion::value,
                "unknown-value",
                GitHubWebhookCheckRunCheckSuiteConclusion.UNRECOGNIZED);
    }
}
