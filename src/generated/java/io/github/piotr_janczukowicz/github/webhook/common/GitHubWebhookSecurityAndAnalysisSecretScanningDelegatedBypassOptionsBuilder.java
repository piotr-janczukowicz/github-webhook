package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder {

    private List<GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer> reviewers;

    private GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder() {}

    public static GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder builder() {
        return new GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder();
    }

    public static GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder builder(final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions from) {
        return new GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder()
                .reviewers(from.reviewers());
    }

    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder reviewers(final List<GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions build() {
        return new GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions(reviewers);
    }
}
