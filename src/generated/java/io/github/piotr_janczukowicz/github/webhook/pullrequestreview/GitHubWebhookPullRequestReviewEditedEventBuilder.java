package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentEditedChanges;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewEditedEventBuilder {

    private GitHubWebhookIssueCommentEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewEditedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookPullRequestReviewEditedReview review;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewEditedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewEditedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewEditedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewEditedEventBuilder builder(final GitHubWebhookPullRequestReviewEditedEvent from) {
        return new GitHubWebhookPullRequestReviewEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .review(from.review())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder changes(final GitHubWebhookIssueCommentEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder pullRequest(final GitHubWebhookPullRequestReviewEditedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder review(final GitHubWebhookPullRequestReviewEditedReview review) {
        this.review = review;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedEvent build() {
        return new GitHubWebhookPullRequestReviewEditedEvent(changes, enterprise, installation, organization, pullRequest, repository, review, sender);
    }
}
