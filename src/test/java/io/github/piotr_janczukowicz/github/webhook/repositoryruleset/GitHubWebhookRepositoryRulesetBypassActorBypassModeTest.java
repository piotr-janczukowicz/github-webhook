package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetBypassActorBypassModeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetBypassActorBypassMode> {

    GitHubWebhookRepositoryRulesetBypassActorBypassModeTest() {
        super(
                GitHubWebhookRepositoryRulesetBypassActorBypassMode.class,
                GitHubWebhookRepositoryRulesetBypassActorBypassMode::of,
                GitHubWebhookRepositoryRulesetBypassActorBypassMode::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetBypassActorBypassMode.UNRECOGNIZED);
    }
}
