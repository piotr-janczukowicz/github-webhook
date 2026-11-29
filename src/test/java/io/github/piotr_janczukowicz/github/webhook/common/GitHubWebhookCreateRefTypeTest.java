package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCreateRefTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookCreateRefType> {

    GitHubWebhookCreateRefTypeTest() {
        super(
                GitHubWebhookCreateRefType.class,
                GitHubWebhookCreateRefType::of,
                GitHubWebhookCreateRefType::value,
                "unknown-value",
                GitHubWebhookCreateRefType.UNRECOGNIZED);
    }
}
