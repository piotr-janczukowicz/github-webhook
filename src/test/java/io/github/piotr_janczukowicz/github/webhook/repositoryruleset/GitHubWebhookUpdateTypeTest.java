package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookUpdateTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookUpdateType> {

    GitHubWebhookUpdateTypeTest() {
        super(
                GitHubWebhookUpdateType.class,
                GitHubWebhookUpdateType::of,
                GitHubWebhookUpdateType::value,
                "unknown-value",
                GitHubWebhookUpdateType.UNRECOGNIZED);
    }
}
