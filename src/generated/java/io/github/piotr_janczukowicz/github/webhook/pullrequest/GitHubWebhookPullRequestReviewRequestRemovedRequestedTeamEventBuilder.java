package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam requestedTeam;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder() {}

    public static GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder builder(final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent from) {
        return new GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .requestedTeam(from.requestedTeam())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder pullRequest(final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder requestedTeam(final GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam requestedTeam) {
        this.requestedTeam = requestedTeam;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent build() {
        return new GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent(enterprise, installation, number, organization, pullRequest, repository, requestedTeam, sender);
    }
}
