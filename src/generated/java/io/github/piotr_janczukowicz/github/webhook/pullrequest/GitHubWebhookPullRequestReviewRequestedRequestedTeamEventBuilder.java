package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;

@Generated
public final class GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewRequestedRequestedTeamPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookTeam requestedTeam;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder() {}

    public static GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder builder(final GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent from) {
        return new GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .requestedTeam(from.requestedTeam())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder pullRequest(final GitHubWebhookPullRequestReviewRequestedRequestedTeamPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder requestedTeam(final GitHubWebhookTeam requestedTeam) {
        this.requestedTeam = requestedTeam;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent build() {
        return new GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent(enterprise, installation, number, organization, pullRequest, repository, requestedTeam, sender);
    }
}
