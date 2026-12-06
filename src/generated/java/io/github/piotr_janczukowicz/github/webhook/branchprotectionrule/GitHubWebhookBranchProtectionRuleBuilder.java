package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookBranchProtectionRuleBuilder {

    private boolean adminEnforced;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel allowDeletionsEnforcementLevel;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel allowForcePushesEnforcementLevel;
    private List<String> authorizedActorNames;
    private boolean authorizedActorsOnly;
    private boolean authorizedDismissalActorsOnly;
    private Boolean createProtected;
    private Instant createdAt;
    private boolean dismissStaleReviewsOnPush;
    private long id;
    private boolean ignoreApprovalsFromContributors;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel linearHistoryRequirementEnforcementLevel;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel lockBranchEnforcementLevel;
    private Boolean lockAllowsForkSync;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel mergeQueueEnforcementLevel;
    private String name;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel pullRequestReviewsEnforcementLevel;
    private long repositoryId;
    private boolean requireCodeOwnerReview;
    private Boolean requireLastPushApproval;
    private int requiredApprovingReviewCount;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredConversationResolutionLevel;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredDeploymentsEnforcementLevel;
    private List<String> requiredStatusChecks;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredStatusChecksEnforcementLevel;
    private GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel signatureRequirementEnforcementLevel;
    private boolean strictRequiredStatusChecksPolicy;
    private Instant updatedAt;

    private GitHubWebhookBranchProtectionRuleBuilder() {}

    public static GitHubWebhookBranchProtectionRuleBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleBuilder builder(final GitHubWebhookBranchProtectionRule from) {
        return new GitHubWebhookBranchProtectionRuleBuilder()
                .adminEnforced(from.adminEnforced())
                .allowDeletionsEnforcementLevel(from.allowDeletionsEnforcementLevel())
                .allowForcePushesEnforcementLevel(from.allowForcePushesEnforcementLevel())
                .authorizedActorNames(from.authorizedActorNames())
                .authorizedActorsOnly(from.authorizedActorsOnly())
                .authorizedDismissalActorsOnly(from.authorizedDismissalActorsOnly())
                .createProtected(from.createProtected())
                .createdAt(from.createdAt())
                .dismissStaleReviewsOnPush(from.dismissStaleReviewsOnPush())
                .id(from.id())
                .ignoreApprovalsFromContributors(from.ignoreApprovalsFromContributors())
                .linearHistoryRequirementEnforcementLevel(from.linearHistoryRequirementEnforcementLevel())
                .lockBranchEnforcementLevel(from.lockBranchEnforcementLevel())
                .lockAllowsForkSync(from.lockAllowsForkSync())
                .mergeQueueEnforcementLevel(from.mergeQueueEnforcementLevel())
                .name(from.name())
                .pullRequestReviewsEnforcementLevel(from.pullRequestReviewsEnforcementLevel())
                .repositoryId(from.repositoryId())
                .requireCodeOwnerReview(from.requireCodeOwnerReview())
                .requireLastPushApproval(from.requireLastPushApproval())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requiredConversationResolutionLevel(from.requiredConversationResolutionLevel())
                .requiredDeploymentsEnforcementLevel(from.requiredDeploymentsEnforcementLevel())
                .requiredStatusChecks(from.requiredStatusChecks())
                .requiredStatusChecksEnforcementLevel(from.requiredStatusChecksEnforcementLevel())
                .signatureRequirementEnforcementLevel(from.signatureRequirementEnforcementLevel())
                .strictRequiredStatusChecksPolicy(from.strictRequiredStatusChecksPolicy())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookBranchProtectionRuleBuilder adminEnforced(final boolean adminEnforced) {
        this.adminEnforced = adminEnforced;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder allowDeletionsEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel allowDeletionsEnforcementLevel) {
        this.allowDeletionsEnforcementLevel = allowDeletionsEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder allowForcePushesEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel allowForcePushesEnforcementLevel) {
        this.allowForcePushesEnforcementLevel = allowForcePushesEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder authorizedActorNames(final List<String> authorizedActorNames) {
        this.authorizedActorNames = authorizedActorNames;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder authorizedActorsOnly(final boolean authorizedActorsOnly) {
        this.authorizedActorsOnly = authorizedActorsOnly;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder authorizedDismissalActorsOnly(final boolean authorizedDismissalActorsOnly) {
        this.authorizedDismissalActorsOnly = authorizedDismissalActorsOnly;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder createProtected(final Boolean createProtected) {
        this.createProtected = createProtected;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder dismissStaleReviewsOnPush(final boolean dismissStaleReviewsOnPush) {
        this.dismissStaleReviewsOnPush = dismissStaleReviewsOnPush;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder ignoreApprovalsFromContributors(final boolean ignoreApprovalsFromContributors) {
        this.ignoreApprovalsFromContributors = ignoreApprovalsFromContributors;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder linearHistoryRequirementEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel linearHistoryRequirementEnforcementLevel) {
        this.linearHistoryRequirementEnforcementLevel = linearHistoryRequirementEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder lockBranchEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel lockBranchEnforcementLevel) {
        this.lockBranchEnforcementLevel = lockBranchEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder lockAllowsForkSync(final Boolean lockAllowsForkSync) {
        this.lockAllowsForkSync = lockAllowsForkSync;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder mergeQueueEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel mergeQueueEnforcementLevel) {
        this.mergeQueueEnforcementLevel = mergeQueueEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder pullRequestReviewsEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel pullRequestReviewsEnforcementLevel) {
        this.pullRequestReviewsEnforcementLevel = pullRequestReviewsEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requireCodeOwnerReview(final boolean requireCodeOwnerReview) {
        this.requireCodeOwnerReview = requireCodeOwnerReview;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requiredApprovingReviewCount(final int requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requiredConversationResolutionLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredConversationResolutionLevel) {
        this.requiredConversationResolutionLevel = requiredConversationResolutionLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requiredDeploymentsEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredDeploymentsEnforcementLevel) {
        this.requiredDeploymentsEnforcementLevel = requiredDeploymentsEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requiredStatusChecks(final List<String> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder requiredStatusChecksEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredStatusChecksEnforcementLevel) {
        this.requiredStatusChecksEnforcementLevel = requiredStatusChecksEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder signatureRequirementEnforcementLevel(final GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel signatureRequirementEnforcementLevel) {
        this.signatureRequirementEnforcementLevel = signatureRequirementEnforcementLevel;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder strictRequiredStatusChecksPolicy(final boolean strictRequiredStatusChecksPolicy) {
        this.strictRequiredStatusChecksPolicy = strictRequiredStatusChecksPolicy;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookBranchProtectionRule build() {
        return new GitHubWebhookBranchProtectionRule(adminEnforced, allowDeletionsEnforcementLevel, allowForcePushesEnforcementLevel, authorizedActorNames, authorizedActorsOnly, authorizedDismissalActorsOnly, createProtected, createdAt, dismissStaleReviewsOnPush, id, ignoreApprovalsFromContributors, linearHistoryRequirementEnforcementLevel, lockBranchEnforcementLevel, lockAllowsForkSync, mergeQueueEnforcementLevel, name, pullRequestReviewsEnforcementLevel, repositoryId, requireCodeOwnerReview, requireLastPushApproval, requiredApprovingReviewCount, requiredConversationResolutionLevel, requiredDeploymentsEnforcementLevel, requiredStatusChecks, requiredStatusChecksEnforcementLevel, signatureRequirementEnforcementLevel, strictRequiredStatusChecksPolicy, updatedAt);
    }
}
