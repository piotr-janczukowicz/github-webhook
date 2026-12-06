package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder {

    private GitHubWebhookProjectCardEditedChangesNote configuration;
    private GitHubWebhookProjectCardEditedChangesNote ruleType;
    private GitHubWebhookProjectCardEditedChangesNote pattern;

    private GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder builder(final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges from) {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder()
                .configuration(from.configuration())
                .ruleType(from.ruleType())
                .pattern(from.pattern());
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder configuration(final GitHubWebhookProjectCardEditedChangesNote configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder ruleType(final GitHubWebhookProjectCardEditedChangesNote ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder pattern(final GitHubWebhookProjectCardEditedChangesNote pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges build() {
        return new GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges(configuration, ruleType, pattern);
    }
}
