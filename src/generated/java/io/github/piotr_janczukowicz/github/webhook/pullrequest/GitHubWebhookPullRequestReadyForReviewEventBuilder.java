package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReadyForReviewEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReadyForReviewEventBuilder() {}

    public static GitHubWebhookPullRequestReadyForReviewEventBuilder builder() {
        return new GitHubWebhookPullRequestReadyForReviewEventBuilder();
    }

    public static GitHubWebhookPullRequestReadyForReviewEventBuilder builder(final GitHubWebhookPullRequestReadyForReviewEvent from) {
        return new GitHubWebhookPullRequestReadyForReviewEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder pullRequest(final GitHubWebhookPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReadyForReviewEvent build() {
        return new GitHubWebhookPullRequestReadyForReviewEvent(enterprise, installation, number, organization, pullRequest, repository, sender);
    }
}
