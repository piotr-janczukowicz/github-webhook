package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecurityAndAnalysisChangesBuilder {

    private GitHubWebhookSecurityAndAnalysisChangesFrom from;

    private GitHubWebhookSecurityAndAnalysisChangesBuilder() {}

    public static GitHubWebhookSecurityAndAnalysisChangesBuilder builder() {
        return new GitHubWebhookSecurityAndAnalysisChangesBuilder();
    }

    public static GitHubWebhookSecurityAndAnalysisChangesBuilder builder(final GitHubWebhookSecurityAndAnalysisChanges source) {
        return new GitHubWebhookSecurityAndAnalysisChangesBuilder()
                .from(source.from());
    }

    public GitHubWebhookSecurityAndAnalysisChangesBuilder from(final GitHubWebhookSecurityAndAnalysisChangesFrom from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisChanges build() {
        return new GitHubWebhookSecurityAndAnalysisChanges(from);
    }
}
