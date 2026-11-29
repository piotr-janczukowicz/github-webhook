package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean from) {}
