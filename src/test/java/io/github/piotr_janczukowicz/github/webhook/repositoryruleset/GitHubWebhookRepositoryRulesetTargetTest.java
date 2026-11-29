package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetTargetTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetTarget> {

    GitHubWebhookRepositoryRulesetTargetTest() {
        super(
                GitHubWebhookRepositoryRulesetTarget.class,
                GitHubWebhookRepositoryRulesetTarget::of,
                GitHubWebhookRepositoryRulesetTarget::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetTarget.UNRECOGNIZED);
    }
}
