package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLink;

@Generated
public final class GitHubWebhookPullRequestReviewEditedReviewLinksBuilder {

    private GitHubWebhookLink html;
    private GitHubWebhookLink pullRequest;

    private GitHubWebhookPullRequestReviewEditedReviewLinksBuilder() {}

    public static GitHubWebhookPullRequestReviewEditedReviewLinksBuilder builder() {
        return new GitHubWebhookPullRequestReviewEditedReviewLinksBuilder();
    }

    public static GitHubWebhookPullRequestReviewEditedReviewLinksBuilder builder(final GitHubWebhookPullRequestReviewEditedReviewLinks from) {
        return new GitHubWebhookPullRequestReviewEditedReviewLinksBuilder()
                .html(from.html())
                .pullRequest(from.pullRequest());
    }

    public GitHubWebhookPullRequestReviewEditedReviewLinksBuilder html(final GitHubWebhookLink html) {
        this.html = html;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewLinksBuilder pullRequest(final GitHubWebhookLink pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewLinks build() {
        return new GitHubWebhookPullRequestReviewEditedReviewLinks(html, pullRequest);
    }
}
