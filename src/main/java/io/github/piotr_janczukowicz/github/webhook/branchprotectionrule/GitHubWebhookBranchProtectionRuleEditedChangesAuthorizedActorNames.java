package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames(List<String> from) {
    public GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames {
        requireNonNull(from, "from");
    }
}
