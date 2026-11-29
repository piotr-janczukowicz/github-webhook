package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMetaDeletedHookConfigContentTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookMetaDeletedHookConfigContentType> {

    GitHubWebhookMetaDeletedHookConfigContentTypeTest() {
        super(
                GitHubWebhookMetaDeletedHookConfigContentType.class,
                GitHubWebhookMetaDeletedHookConfigContentType::of,
                GitHubWebhookMetaDeletedHookConfigContentType::value,
                "unknown-value",
                GitHubWebhookMetaDeletedHookConfigContentType.UNRECOGNIZED);
    }
}
