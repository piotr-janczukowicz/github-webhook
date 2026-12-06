package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer(
        long reviewerId,
        GitHubWebhookOptionsReviewerReviewerType reviewerType,
        @Nullable GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode mode) {
    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer {
        requireNonNull(reviewerType, "reviewerType");
    }
}
