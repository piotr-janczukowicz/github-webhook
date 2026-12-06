package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder {

    private GitHubWebhookRepositoryRulesetConditionsForRefNames condition;
    private GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges changes;

    private GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder builder(final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder()
                .condition(from.condition())
                .changes(from.changes());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder condition(final GitHubWebhookRepositoryRulesetConditionsForRefNames condition) {
        this.condition = condition;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder changes(final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated build() {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated(condition, changes);
    }
}
