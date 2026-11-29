package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckRunCheckSuiteStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckRunCheckSuiteStatus> {

    GitHubWebhookCheckRunCheckSuiteStatusTest() {
        super(
                GitHubWebhookCheckRunCheckSuiteStatus.class,
                GitHubWebhookCheckRunCheckSuiteStatus::of,
                GitHubWebhookCheckRunCheckSuiteStatus::value,
                "unknown-value",
                GitHubWebhookCheckRunCheckSuiteStatus.UNRECOGNIZED);
    }
}
