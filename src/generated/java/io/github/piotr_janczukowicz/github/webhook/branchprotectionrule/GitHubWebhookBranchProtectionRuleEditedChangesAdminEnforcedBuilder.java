package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder {

    private Boolean from;

    private GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder() {}

    public static GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder builder(final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced source) {
        return new GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder()
                .from(source.from());
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder from(final Boolean from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced build() {
        return new GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced(from);
    }
}
