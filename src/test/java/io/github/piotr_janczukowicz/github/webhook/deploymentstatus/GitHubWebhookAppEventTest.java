package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookAppEventTest extends AbstractOpenStringEnumTest<GitHubWebhookAppEvent> {

    GitHubWebhookAppEventTest() {
        super(
                GitHubWebhookAppEvent.class,
                GitHubWebhookAppEvent::of,
                GitHubWebhookAppEvent::value,
                "unknown-value",
                GitHubWebhookAppEvent.UNRECOGNIZED);
    }
}
