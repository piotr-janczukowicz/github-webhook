package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckSuiteRequestedCheckSuiteAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent> {

    GitHubWebhookCheckSuiteRequestedCheckSuiteAppEventTest() {
        super(
                GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent.class,
                GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent::of,
                GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent::value,
                "unknown-value",
                GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent.UNRECOGNIZED);
    }
}
