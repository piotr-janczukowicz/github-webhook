package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewDismissedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimplePullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookPullRequestReviewDismissedReview review;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewDismissedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewDismissedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewDismissedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewDismissedEventBuilder builder(final GitHubWebhookPullRequestReviewDismissedEvent from) {
        return new GitHubWebhookPullRequestReviewDismissedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .review(from.review())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder pullRequest(final GitHubWebhookSimplePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder review(final GitHubWebhookPullRequestReviewDismissedReview review) {
        this.review = review;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedEvent build() {
        return new GitHubWebhookPullRequestReviewDismissedEvent(enterprise, installation, organization, pullRequest, repository, review, sender);
    }
}
