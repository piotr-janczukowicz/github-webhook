package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss(
        @Nullable Double percentage, @Nullable Double percentile) {}
