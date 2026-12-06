package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder {

    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus status;

    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder() {}

    public static GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder builder() {
        return new GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder();
    }

    public static GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder builder(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity from) {
        return new GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder()
                .status(from.status());
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder status(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity build() {
        return new GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity(status);
    }
}
