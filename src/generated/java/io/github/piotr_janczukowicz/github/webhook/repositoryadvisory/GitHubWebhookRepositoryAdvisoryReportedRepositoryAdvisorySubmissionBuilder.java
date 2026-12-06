package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder {

    private boolean accepted;

    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder() {}

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder builder() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder();
    }

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder builder(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission from) {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder()
                .accepted(from.accepted());
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder accepted(final boolean accepted) {
        this.accepted = accepted;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission build() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission(accepted);
    }
}
