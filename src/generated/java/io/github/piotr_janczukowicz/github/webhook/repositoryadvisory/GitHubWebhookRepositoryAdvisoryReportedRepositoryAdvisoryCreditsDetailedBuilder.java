package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder {

    private GitHubWebhookSimpleUser user;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType type;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState state;

    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder() {}

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder builder() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder();
    }

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder builder(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed from) {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder()
                .user(from.user())
                .type(from.type())
                .state(from.state());
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder user(final GitHubWebhookSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder type(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder state(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed build() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed(user, type, state);
    }
}
