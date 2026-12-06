package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookIssueAssignee requestedReviewer;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder() {}

    public static GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder builder(final GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent from) {
        return new GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .requestedReviewer(from.requestedReviewer())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder pullRequest(final GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder requestedReviewer(final GitHubWebhookIssueAssignee requestedReviewer) {
        this.requestedReviewer = requestedReviewer;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent build() {
        return new GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent(enterprise, installation, number, organization, pullRequest, repository, requestedReviewer, sender);
    }
}
