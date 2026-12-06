package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder {

    private List<GitHubWebhookRepositoryRulesetRule> added;
    private List<GitHubWebhookRepositoryRulesetRule> deleted;
    private List<GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated> updated;

    private GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder builder(final GitHubWebhookRepositoryRulesetEditedChangesRules from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder()
                .added(from.added())
                .deleted(from.deleted())
                .updated(from.updated());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder added(final List<GitHubWebhookRepositoryRulesetRule> added) {
        this.added = added;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder deleted(final List<GitHubWebhookRepositoryRulesetRule> deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder updated(final List<GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated> updated) {
        this.updated = updated;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRules build() {
        return new GitHubWebhookRepositoryRulesetEditedChangesRules(added, deleted, updated);
    }
}
