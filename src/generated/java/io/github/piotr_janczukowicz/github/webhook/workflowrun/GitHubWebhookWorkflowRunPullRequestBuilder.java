package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequestBase;

@Generated
public final class GitHubWebhookWorkflowRunPullRequestBuilder {

    private GitHubWebhookCheckRunPullRequestBase base;
    private GitHubWebhookCheckRunPullRequestBase head;
    private long id;
    private double number;
    private String url;

    private GitHubWebhookWorkflowRunPullRequestBuilder() {}

    public static GitHubWebhookWorkflowRunPullRequestBuilder builder() {
        return new GitHubWebhookWorkflowRunPullRequestBuilder();
    }

    public static GitHubWebhookWorkflowRunPullRequestBuilder builder(final GitHubWebhookWorkflowRunPullRequest from) {
        return new GitHubWebhookWorkflowRunPullRequestBuilder()
                .base(from.base())
                .head(from.head())
                .id(from.id())
                .number(from.number())
                .url(from.url());
    }

    public GitHubWebhookWorkflowRunPullRequestBuilder base(final GitHubWebhookCheckRunPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookWorkflowRunPullRequestBuilder head(final GitHubWebhookCheckRunPullRequestBase head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookWorkflowRunPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowRunPullRequestBuilder number(final double number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookWorkflowRunPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowRunPullRequest build() {
        return new GitHubWebhookWorkflowRunPullRequest(base, head, id, number, url);
    }
}
