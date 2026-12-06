package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewCommentCreatedEventBuilder {

    private GitHubWebhookPullRequestReviewCommentCreatedComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewCommentCreatedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewCommentCreatedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentCreatedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentCreatedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentCreatedEventBuilder builder(final GitHubWebhookPullRequestReviewCommentCreatedEvent from) {
        return new GitHubWebhookPullRequestReviewCommentCreatedEventBuilder()
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder comment(final GitHubWebhookPullRequestReviewCommentCreatedComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder pullRequest(final GitHubWebhookPullRequestReviewCommentCreatedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedEvent build() {
        return new GitHubWebhookPullRequestReviewCommentCreatedEvent(comment, enterprise, installation, organization, pullRequest, repository, sender);
    }
}
