package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentEditedChanges;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReviewComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewCommentEditedEventBuilder {

    private GitHubWebhookIssueCommentEditedChanges changes;
    private GitHubWebhookReviewComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewCommentEditedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewCommentEditedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentEditedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentEditedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentEditedEventBuilder builder(final GitHubWebhookPullRequestReviewCommentEditedEvent from) {
        return new GitHubWebhookPullRequestReviewCommentEditedEventBuilder()
                .changes(from.changes())
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder changes(final GitHubWebhookIssueCommentEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder comment(final GitHubWebhookReviewComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder pullRequest(final GitHubWebhookPullRequestReviewCommentEditedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentEditedEvent build() {
        return new GitHubWebhookPullRequestReviewCommentEditedEvent(changes, comment, enterprise, installation, organization, pullRequest, repository, sender);
    }
}
