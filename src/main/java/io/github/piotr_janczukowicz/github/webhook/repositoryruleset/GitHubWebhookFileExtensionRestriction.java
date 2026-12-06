package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookFileExtensionRestriction(
        GitHubWebhookFileExtensionRestrictionType type,
        @Nullable GitHubWebhookFileExtensionRestrictionParameters parameters)
        implements GitHubWebhookRepositoryRulesetRule {
    public GitHubWebhookFileExtensionRestriction {
        requireNonNull(type, "type");
    }
}
