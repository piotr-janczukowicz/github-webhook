package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetBypassActorActorTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetBypassActorActorType> {

    GitHubWebhookRepositoryRulesetBypassActorActorTypeTest() {
        super(
                GitHubWebhookRepositoryRulesetBypassActorActorType.class,
                GitHubWebhookRepositoryRulesetBypassActorActorType::of,
                GitHubWebhookRepositoryRulesetBypassActorActorType::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetBypassActorActorType.UNRECOGNIZED);
    }
}
