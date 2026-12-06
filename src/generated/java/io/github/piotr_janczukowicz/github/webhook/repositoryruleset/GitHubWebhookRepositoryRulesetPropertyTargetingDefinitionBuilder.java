package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder {

    private String name;
    private List<String> propertyValues;
    private GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource source;

    private GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder() {}

    public static GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder builder() {
        return new GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder();
    }

    public static GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder builder(final GitHubWebhookRepositoryRulesetPropertyTargetingDefinition from) {
        return new GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder()
                .name(from.name())
                .propertyValues(from.propertyValues())
                .source(from.source());
    }

    public GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder propertyValues(final List<String> propertyValues) {
        this.propertyValues = propertyValues;
        return this;
    }

    public GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder source(final GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource source) {
        this.source = source;
        return this;
    }

    public GitHubWebhookRepositoryRulesetPropertyTargetingDefinition build() {
        return new GitHubWebhookRepositoryRulesetPropertyTargetingDefinition(name, propertyValues, source);
    }
}
