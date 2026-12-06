package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesBuilder {

    private GitHubWebhookProjectCardEditedChangesNote name;
    private GitHubWebhookProjectCardEditedChangesNote enforcement;
    private GitHubWebhookRepositoryRulesetEditedChangesConditions conditions;
    private GitHubWebhookRepositoryRulesetEditedChangesRules rules;

    private GitHubWebhookRepositoryRulesetEditedChangesBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesBuilder builder(final GitHubWebhookRepositoryRulesetEditedChanges from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesBuilder name(final GitHubWebhookProjectCardEditedChangesNote name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesBuilder enforcement(final GitHubWebhookProjectCardEditedChangesNote enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesBuilder conditions(final GitHubWebhookRepositoryRulesetEditedChangesConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesBuilder rules(final GitHubWebhookRepositoryRulesetEditedChangesRules rules) {
        this.rules = rules;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChanges build() {
        return new GitHubWebhookRepositoryRulesetEditedChanges(name, enforcement, conditions, rules);
    }
}
