package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder {

    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel from;

    private GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder() {}

    public static GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder builder() {
        return new GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder();
    }

    public static GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder builder(final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel source) {
        return new GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder()
                .from(source.from());
    }

    public GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder from(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel build() {
        return new GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel(from);
    }
}
