package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckSuiteRequestedCheckSuiteStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckSuiteRequestedCheckSuiteStatus> {

    GitHubWebhookCheckSuiteRequestedCheckSuiteStatusTest() {
        super(
                GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.class,
                GitHubWebhookCheckSuiteRequestedCheckSuiteStatus::of,
                GitHubWebhookCheckSuiteRequestedCheckSuiteStatus::value,
                "unknown-value",
                GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.UNRECOGNIZED);
    }
}
