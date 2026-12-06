package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder {

    private List<GitHubWebhookRepositoryRulesetConditionsForRefNames> added;
    private List<GitHubWebhookRepositoryRulesetConditionsForRefNames> deleted;
    private List<GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated> updated;

    private GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder builder(final GitHubWebhookRepositoryRulesetEditedChangesConditions from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder()
                .added(from.added())
                .deleted(from.deleted())
                .updated(from.updated());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder added(final List<GitHubWebhookRepositoryRulesetConditionsForRefNames> added) {
        this.added = added;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder deleted(final List<GitHubWebhookRepositoryRulesetConditionsForRefNames> deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder updated(final List<GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated> updated) {
        this.updated = updated;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditions build() {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditions(added, deleted, updated);
    }
}
