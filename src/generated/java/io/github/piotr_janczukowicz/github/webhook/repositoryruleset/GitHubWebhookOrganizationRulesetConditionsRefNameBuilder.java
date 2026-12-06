package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookOrganizationRulesetConditionsRefNameBuilder {

    private List<String> include;
    private List<String> exclude;

    private GitHubWebhookOrganizationRulesetConditionsRefNameBuilder() {}

    public static GitHubWebhookOrganizationRulesetConditionsRefNameBuilder builder() {
        return new GitHubWebhookOrganizationRulesetConditionsRefNameBuilder();
    }

    public static GitHubWebhookOrganizationRulesetConditionsRefNameBuilder builder(final GitHubWebhookOrganizationRulesetConditionsRefName from) {
        return new GitHubWebhookOrganizationRulesetConditionsRefNameBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubWebhookOrganizationRulesetConditionsRefNameBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRefNameBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRefName build() {
        return new GitHubWebhookOrganizationRulesetConditionsRefName(include, exclude);
    }
}
