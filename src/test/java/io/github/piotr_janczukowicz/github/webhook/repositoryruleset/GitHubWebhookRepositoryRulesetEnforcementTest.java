package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetEnforcementTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetEnforcement> {

    GitHubWebhookRepositoryRulesetEnforcementTest() {
        super(
                GitHubWebhookRepositoryRulesetEnforcement.class,
                GitHubWebhookRepositoryRulesetEnforcement::of,
                GitHubWebhookRepositoryRulesetEnforcement::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetEnforcement.UNRECOGNIZED);
    }
}
