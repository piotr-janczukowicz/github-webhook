package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookFullRepositorySecurityAndAnalysis;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSecurityAndAnalysisChangesFrom(
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis) {}
