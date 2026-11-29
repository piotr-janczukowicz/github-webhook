package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent> {

    GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEventTest() {
        super(
                GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent.class,
                GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent::of,
                GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent::value,
                "unknown-value",
                GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent.UNRECOGNIZED);
    }
}
