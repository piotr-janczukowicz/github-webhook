package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckSuiteCompletedCheckSuiteStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckSuiteCompletedCheckSuiteStatus> {

    GitHubWebhookCheckSuiteCompletedCheckSuiteStatusTest() {
        super(
                GitHubWebhookCheckSuiteCompletedCheckSuiteStatus.class,
                GitHubWebhookCheckSuiteCompletedCheckSuiteStatus::of,
                GitHubWebhookCheckSuiteCompletedCheckSuiteStatus::value,
                "unknown-value",
                GitHubWebhookCheckSuiteCompletedCheckSuiteStatus.UNRECOGNIZED);
    }
}
