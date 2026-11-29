package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookActorTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookActorType> {

    GitHubWebhookActorTypeTest() {
        super(
                GitHubWebhookActorType.class,
                GitHubWebhookActorType::of,
                GitHubWebhookActorType::value,
                "unknown-value",
                GitHubWebhookActorType.UNRECOGNIZED);
    }
}
