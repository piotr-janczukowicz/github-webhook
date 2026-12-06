package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecurityAndAnalysisChanges(
        @Nullable GitHubWebhookSecurityAndAnalysisChangesFrom from) {}
