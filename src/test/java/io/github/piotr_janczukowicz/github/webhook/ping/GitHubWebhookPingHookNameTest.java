package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPingHookNameTest extends AbstractOpenStringEnumTest<GitHubWebhookPingHookName> {

    GitHubWebhookPingHookNameTest() {
        super(
                GitHubWebhookPingHookName.class,
                GitHubWebhookPingHookName::of,
                GitHubWebhookPingHookName::value,
                "unknown-value",
                GitHubWebhookPingHookName.UNRECOGNIZED);
    }
}
