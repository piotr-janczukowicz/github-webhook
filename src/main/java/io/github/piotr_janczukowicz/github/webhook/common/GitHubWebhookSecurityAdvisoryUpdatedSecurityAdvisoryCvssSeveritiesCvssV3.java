package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String vectorString,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Double score) {}
