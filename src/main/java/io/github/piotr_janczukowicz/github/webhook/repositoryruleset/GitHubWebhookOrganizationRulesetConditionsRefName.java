package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookOrganizationRulesetConditionsRefName(
        @Nullable List<String> include, @Nullable List<String> exclude) {}
