package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetCurrentUserCanBypassTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetCurrentUserCanBypass> {

    GitHubWebhookRepositoryRulesetCurrentUserCanBypassTest() {
        super(
                GitHubWebhookRepositoryRulesetCurrentUserCanBypass.class,
                GitHubWebhookRepositoryRulesetCurrentUserCanBypass::of,
                GitHubWebhookRepositoryRulesetCurrentUserCanBypass::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetCurrentUserCanBypass.UNRECOGNIZED);
    }
}
