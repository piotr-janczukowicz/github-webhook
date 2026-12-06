package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder {

    private String login;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType type;

    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder() {}

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder builder() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder();
    }

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder builder(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit from) {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder()
                .login(from.login())
                .type(from.type());
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder type(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit build() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit(login, type);
    }
}
