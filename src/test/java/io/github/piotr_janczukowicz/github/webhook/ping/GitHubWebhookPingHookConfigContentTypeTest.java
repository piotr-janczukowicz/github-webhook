package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPingHookConfigContentTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPingHookConfigContentType> {

    GitHubWebhookPingHookConfigContentTypeTest() {
        super(
                GitHubWebhookPingHookConfigContentType.class,
                GitHubWebhookPingHookConfigContentType::of,
                GitHubWebhookPingHookConfigContentType::value,
                "unknown-value",
                GitHubWebhookPingHookConfigContentType.UNRECOGNIZED);
    }
}
