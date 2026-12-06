package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReviewComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewCommentDeletedEventBuilder {

    private GitHubWebhookReviewComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewCommentDeletedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewCommentDeletedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentDeletedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentDeletedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentDeletedEventBuilder builder(final GitHubWebhookPullRequestReviewCommentDeletedEvent from) {
        return new GitHubWebhookPullRequestReviewCommentDeletedEventBuilder()
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder comment(final GitHubWebhookReviewComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder pullRequest(final GitHubWebhookPullRequestReviewCommentDeletedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedEvent build() {
        return new GitHubWebhookPullRequestReviewCommentDeletedEvent(comment, enterprise, installation, organization, pullRequest, repository, sender);
    }
}
