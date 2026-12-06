package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder {

    private List<GitHubWebhookRepositoryRulesetPropertyTargetingDefinition> include;
    private List<GitHubWebhookRepositoryRulesetPropertyTargetingDefinition> exclude;

    private GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder() {}

    public static GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder builder() {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder();
    }

    public static GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder builder(final GitHubWebhookOrganizationRulesetConditionsRepositoryProperty from) {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder include(final List<GitHubWebhookRepositoryRulesetPropertyTargetingDefinition> include) {
        this.include = include;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder exclude(final List<GitHubWebhookRepositoryRulesetPropertyTargetingDefinition> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryProperty build() {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryProperty(include, exclude);
    }
}
