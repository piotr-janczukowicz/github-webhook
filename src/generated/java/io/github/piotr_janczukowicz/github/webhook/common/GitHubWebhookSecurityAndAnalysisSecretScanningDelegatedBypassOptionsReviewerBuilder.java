package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder {

    private long reviewerId;
    private GitHubWebhookOptionsReviewerReviewerType reviewerType;
    private GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode mode;

    private GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder() {}

    public static GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder builder() {
        return new GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder();
    }

    public static GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder builder(final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer from) {
        return new GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder()
                .reviewerId(from.reviewerId())
                .reviewerType(from.reviewerType())
                .mode(from.mode());
    }

    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder reviewerId(final long reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder reviewerType(final GitHubWebhookOptionsReviewerReviewerType reviewerType) {
        this.reviewerType = reviewerType;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder mode(final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode mode) {
        this.mode = mode;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer build() {
        return new GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer(reviewerId, reviewerType, mode);
    }
}
