package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPingHookConfigInsecureSslTextTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPingHookConfigInsecureSslText> {

    GitHubWebhookPingHookConfigInsecureSslTextTest() {
        super(
                GitHubWebhookPingHookConfigInsecureSslText.class,
                GitHubWebhookPingHookConfigInsecureSslText::of,
                GitHubWebhookPingHookConfigInsecureSslText::value,
                "unknown-value",
                GitHubWebhookPingHookConfigInsecureSslText.UNRECOGNIZED);
    }
}
