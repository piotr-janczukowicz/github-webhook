package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRequiredStatusChecksTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRequiredStatusChecksType> {

    GitHubWebhookRequiredStatusChecksTypeTest() {
        super(
                GitHubWebhookRequiredStatusChecksType.class,
                GitHubWebhookRequiredStatusChecksType::of,
                GitHubWebhookRequiredStatusChecksType::value,
                "unknown-value",
                GitHubWebhookRequiredStatusChecksType.UNRECOGNIZED);
    }
}
