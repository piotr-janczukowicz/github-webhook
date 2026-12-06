package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions(
        @Nullable List<GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer> reviewers) {}
