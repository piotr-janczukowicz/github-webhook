package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel(
        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel from) {
    public GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel {
        requireNonNull(from, "from");
    }
}
