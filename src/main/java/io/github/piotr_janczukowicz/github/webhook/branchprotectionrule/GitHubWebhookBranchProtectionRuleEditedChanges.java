package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookBranchProtectionRuleEditedChanges(
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced adminEnforced,
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames authorizedActorNames,
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced authorizedActorsOnly,
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced authorizedDismissalActorsOnly,

        @Nullable GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel linearHistoryRequirementEnforcementLevel,

        @Nullable GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel lockBranchEnforcementLevel,
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced lockAllowsForkSync,
        @Nullable GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel pullRequestReviewsEnforcementLevel,
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced requireLastPushApproval,
        @Nullable GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames requiredStatusChecks,

        @Nullable GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel requiredStatusChecksEnforcementLevel) {}
