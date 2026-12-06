package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookRequiredLinearHistory(GitHubWebhookRequiredLinearHistoryType type)
        implements GitHubWebhookRepositoryRulesetRule {
    public GitHubWebhookRequiredLinearHistory {
        requireNonNull(type, "type");
    }
}
