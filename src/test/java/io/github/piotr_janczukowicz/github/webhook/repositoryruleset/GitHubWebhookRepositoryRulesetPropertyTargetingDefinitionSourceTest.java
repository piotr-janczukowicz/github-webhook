package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSourceTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource> {

    GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSourceTest() {
        super(
                GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource.class,
                GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource::of,
                GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource::value,
                "unknown-value",
                GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource.UNRECOGNIZED);
    }
}
