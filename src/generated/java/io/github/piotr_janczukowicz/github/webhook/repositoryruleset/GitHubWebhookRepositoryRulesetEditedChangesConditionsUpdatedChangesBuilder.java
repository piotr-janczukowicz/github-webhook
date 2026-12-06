package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryEditedChangesTopics;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder {

    private GitHubWebhookProjectCardEditedChangesNote conditionType;
    private GitHubWebhookProjectCardEditedChangesNote target;
    private GitHubWebhookRepositoryEditedChangesTopics include;
    private GitHubWebhookRepositoryEditedChangesTopics exclude;

    private GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder builder(final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder()
                .conditionType(from.conditionType())
                .target(from.target())
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder conditionType(final GitHubWebhookProjectCardEditedChangesNote conditionType) {
        this.conditionType = conditionType;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder target(final GitHubWebhookProjectCardEditedChangesNote target) {
        this.target = target;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder include(final GitHubWebhookRepositoryEditedChangesTopics include) {
        this.include = include;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder exclude(final GitHubWebhookRepositoryEditedChangesTopics exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges build() {
        return new GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges(conditionType, target, include, exclude);
    }
}
