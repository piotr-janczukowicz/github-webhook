package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestReviewSubmittedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewSubmittedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookPullRequestReviewEditedReview review;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestReviewSubmittedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewSubmittedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewSubmittedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewSubmittedEventBuilder builder(final GitHubWebhookPullRequestReviewSubmittedEvent from) {
        return new GitHubWebhookPullRequestReviewSubmittedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .review(from.review())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder pullRequest(final GitHubWebhookPullRequestReviewSubmittedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder review(final GitHubWebhookPullRequestReviewEditedReview review) {
        this.review = review;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewSubmittedEvent build() {
        return new GitHubWebhookPullRequestReviewSubmittedEvent(enterprise, installation, organization, pullRequest, repository, review, sender);
    }
}
