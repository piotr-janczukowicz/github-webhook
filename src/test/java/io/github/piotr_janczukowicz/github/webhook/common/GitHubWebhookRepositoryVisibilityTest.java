package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryVisibilityTest extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryVisibility> {

    GitHubWebhookRepositoryVisibilityTest() {
        super(
                GitHubWebhookRepositoryVisibility.class,
                GitHubWebhookRepositoryVisibility::of,
                GitHubWebhookRepositoryVisibility::value,
                "unknown-value",
                GitHubWebhookRepositoryVisibility.UNRECOGNIZED);
    }
}
