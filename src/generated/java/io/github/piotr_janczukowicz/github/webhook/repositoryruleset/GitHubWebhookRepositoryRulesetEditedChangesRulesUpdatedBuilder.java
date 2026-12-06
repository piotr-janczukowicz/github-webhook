package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder {

    private GitHubWebhookRepositoryRulesetRule rule;
    private GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges changes;

    private GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder builder(final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder()
                .rule(from.rule())
                .changes(from.changes());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder rule(final GitHubWebhookRepositoryRulesetRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder changes(final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated build() {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated(rule, changes);
    }
}
