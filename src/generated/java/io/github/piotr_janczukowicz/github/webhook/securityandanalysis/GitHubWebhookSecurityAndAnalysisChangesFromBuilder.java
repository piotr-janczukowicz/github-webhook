package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookFullRepositorySecurityAndAnalysis;

@Generated
public final class GitHubWebhookSecurityAndAnalysisChangesFromBuilder {

    private GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis;

    private GitHubWebhookSecurityAndAnalysisChangesFromBuilder() {}

    public static GitHubWebhookSecurityAndAnalysisChangesFromBuilder builder() {
        return new GitHubWebhookSecurityAndAnalysisChangesFromBuilder();
    }

    public static GitHubWebhookSecurityAndAnalysisChangesFromBuilder builder(final GitHubWebhookSecurityAndAnalysisChangesFrom from) {
        return new GitHubWebhookSecurityAndAnalysisChangesFromBuilder()
                .securityAndAnalysis(from.securityAndAnalysis());
    }

    public GitHubWebhookSecurityAndAnalysisChangesFromBuilder securityAndAnalysis(final GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis) {
        this.securityAndAnalysis = securityAndAnalysis;
        return this;
    }

    public GitHubWebhookSecurityAndAnalysisChangesFrom build() {
        return new GitHubWebhookSecurityAndAnalysisChangesFrom(securityAndAnalysis);
    }
}
