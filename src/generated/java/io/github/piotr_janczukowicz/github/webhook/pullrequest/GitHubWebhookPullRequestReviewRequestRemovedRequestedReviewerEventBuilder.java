package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookUser requestedReviewer;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder() {}

    public static GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder builder(final GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent from) {
        return new GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .requestedReviewer(from.requestedReviewer())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder pullRequest(final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder requestedReviewer(final GitHubWebhookUser requestedReviewer) {
        this.requestedReviewer = requestedReviewer;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent build() {
        return new GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent(enterprise, installation, number, organization, pullRequest, repository, requestedReviewer, sender);
    }
}
