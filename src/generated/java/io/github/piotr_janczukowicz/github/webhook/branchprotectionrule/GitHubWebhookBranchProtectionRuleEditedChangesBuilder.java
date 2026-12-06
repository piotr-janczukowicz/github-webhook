package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookBranchProtectionRuleEditedChangesBuilder {

    private GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced adminEnforced;
    private GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames authorizedActorNames;
    private GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced authorizedActorsOnly;
    private GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced authorizedDismissalActorsOnly;
    private GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel linearHistoryRequirementEnforcementLevel;
    private GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel lockBranchEnforcementLevel;
    private GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced lockAllowsForkSync;
    private GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel pullRequestReviewsEnforcementLevel;
    private GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced requireLastPushApproval;
    private GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames requiredStatusChecks;
    private GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel requiredStatusChecksEnforcementLevel;

    private GitHubWebhookBranchProtectionRuleEditedChangesBuilder() {}

    public static GitHubWebhookBranchProtectionRuleEditedChangesBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleEditedChangesBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleEditedChangesBuilder builder(final GitHubWebhookBranchProtectionRuleEditedChanges from) {
        return new GitHubWebhookBranchProtectionRuleEditedChangesBuilder()
                .adminEnforced(from.adminEnforced())
                .authorizedActorNames(from.authorizedActorNames())
                .authorizedActorsOnly(from.authorizedActorsOnly())
                .authorizedDismissalActorsOnly(from.authorizedDismissalActorsOnly())
                .linearHistoryRequirementEnforcementLevel(from.linearHistoryRequirementEnforcementLevel())
                .lockBranchEnforcementLevel(from.lockBranchEnforcementLevel())
                .lockAllowsForkSync(from.lockAllowsForkSync())
                .pullRequestReviewsEnforcementLevel(from.pullRequestReviewsEnforcementLevel())
                .requireLastPushApproval(from.requireLastPushApproval())
                .requiredStatusChecks(from.requiredStatusChecks())
                .requiredStatusChecksEnforcementLevel(from.requiredStatusChecksEnforcementLevel());
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder adminEnforced(final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced adminEnforced) {
        this.adminEnforced = adminEnforced;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder authorizedActorNames(final GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames authorizedActorNames) {
        this.authorizedActorNames = authorizedActorNames;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder authorizedActorsOnly(final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced authorizedActorsOnly) {
        this.authorizedActorsOnly = authorizedActorsOnly;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder authorizedDismissalActorsOnly(final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced authorizedDismissalActorsOnly) {
        this.authorizedDismissalActorsOnly = authorizedDismissalActorsOnly;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder linearHistoryRequirementEnforcementLevel(final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel linearHistoryRequirementEnforcementLevel) {
        this.linearHistoryRequirementEnforcementLevel = linearHistoryRequirementEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder lockBranchEnforcementLevel(final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel lockBranchEnforcementLevel) {
        this.lockBranchEnforcementLevel = lockBranchEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder lockAllowsForkSync(final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced lockAllowsForkSync) {
        this.lockAllowsForkSync = lockAllowsForkSync;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder pullRequestReviewsEnforcementLevel(final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel pullRequestReviewsEnforcementLevel) {
        this.pullRequestReviewsEnforcementLevel = pullRequestReviewsEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder requireLastPushApproval(final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder requiredStatusChecks(final GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChangesBuilder requiredStatusChecksEnforcementLevel(final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel requiredStatusChecksEnforcementLevel) {
        this.requiredStatusChecksEnforcementLevel = requiredStatusChecksEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedChanges build() {
        return new GitHubWebhookBranchProtectionRuleEditedChanges(adminEnforced, authorizedActorNames, authorizedActorsOnly, authorizedDismissalActorsOnly, linearHistoryRequirementEnforcementLevel, lockBranchEnforcementLevel, lockAllowsForkSync, pullRequestReviewsEnforcementLevel, requireLastPushApproval, requiredStatusChecks, requiredStatusChecksEnforcementLevel);
    }
}
