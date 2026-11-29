package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookBranchProtectionRule(
        boolean adminEnforced,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel allowDeletionsEnforcementLevel,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel allowForcePushesEnforcementLevel,
        List<String> authorizedActorNames,
        boolean authorizedActorsOnly,
        boolean authorizedDismissalActorsOnly,
        @Nullable Boolean createProtected,
        Instant createdAt,
        boolean dismissStaleReviewsOnPush,
        long id,
        boolean ignoreApprovalsFromContributors,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel linearHistoryRequirementEnforcementLevel,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel lockBranchEnforcementLevel,
        @Nullable Boolean lockAllowsForkSync,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel mergeQueueEnforcementLevel,
        String name,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel pullRequestReviewsEnforcementLevel,
        long repositoryId,
        boolean requireCodeOwnerReview,
        @Nullable Boolean requireLastPushApproval,
        int requiredApprovingReviewCount,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredConversationResolutionLevel,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredDeploymentsEnforcementLevel,
        List<String> requiredStatusChecks,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel requiredStatusChecksEnforcementLevel,
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel signatureRequirementEnforcementLevel,
        boolean strictRequiredStatusChecksPolicy,
        Instant updatedAt) {
    public GitHubWebhookBranchProtectionRule {
        requireNonNull(allowDeletionsEnforcementLevel, "allowDeletionsEnforcementLevel");
        requireNonNull(allowForcePushesEnforcementLevel, "allowForcePushesEnforcementLevel");
        requireNonNull(authorizedActorNames, "authorizedActorNames");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(linearHistoryRequirementEnforcementLevel, "linearHistoryRequirementEnforcementLevel");
        requireNonNull(lockBranchEnforcementLevel, "lockBranchEnforcementLevel");
        requireNonNull(mergeQueueEnforcementLevel, "mergeQueueEnforcementLevel");
        requireNonNull(name, "name");
        requireNonNull(pullRequestReviewsEnforcementLevel, "pullRequestReviewsEnforcementLevel");
        requireNonNull(requiredConversationResolutionLevel, "requiredConversationResolutionLevel");
        requireNonNull(requiredDeploymentsEnforcementLevel, "requiredDeploymentsEnforcementLevel");
        requireNonNull(requiredStatusChecks, "requiredStatusChecks");
        requireNonNull(requiredStatusChecksEnforcementLevel, "requiredStatusChecksEnforcementLevel");
        requireNonNull(signatureRequirementEnforcementLevel, "signatureRequirementEnforcementLevel");
        requireNonNull(updatedAt, "updatedAt");
    }
}
