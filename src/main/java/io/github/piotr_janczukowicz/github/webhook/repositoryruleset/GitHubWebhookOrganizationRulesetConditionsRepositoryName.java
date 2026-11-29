package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookOrganizationRulesetConditionsRepositoryName(
        @Nullable List<String> include,
        @Nullable List<String> exclude,
        @JsonProperty("protected") @Nullable Boolean protectedValue) {}
