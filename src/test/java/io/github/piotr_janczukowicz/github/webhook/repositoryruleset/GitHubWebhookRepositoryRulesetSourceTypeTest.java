package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetSourceTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetSourceType> {

    GitHubWebhookRepositoryRulesetSourceTypeTest() {
        super(
                GitHubWebhookRepositoryRulesetSourceType.class,
                GitHubWebhookRepositoryRulesetSourceType::of,
                GitHubWebhookRepositoryRulesetSourceType::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetSourceType.UNRECOGNIZED);
    }
}
