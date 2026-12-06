package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRepositoryRulesetPropertyTargetingDefinition(
        String name,
        List<String> propertyValues,
        @Nullable GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource source) {
    public GitHubWebhookRepositoryRulesetPropertyTargetingDefinition {
        requireNonNull(name, "name");
        requireNonNull(propertyValues, "propertyValues");
    }
}
