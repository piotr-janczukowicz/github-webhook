package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMetaDeletedHookEventTest extends AbstractOpenStringEnumTest<GitHubWebhookMetaDeletedHookEvent> {

    GitHubWebhookMetaDeletedHookEventTest() {
        super(
                GitHubWebhookMetaDeletedHookEvent.class,
                GitHubWebhookMetaDeletedHookEvent::of,
                GitHubWebhookMetaDeletedHookEvent::value,
                "unknown-value",
                GitHubWebhookMetaDeletedHookEvent.UNRECOGNIZED);
    }
}
