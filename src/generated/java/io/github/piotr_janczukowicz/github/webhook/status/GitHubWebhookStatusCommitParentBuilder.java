package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookStatusCommitParentBuilder {

    private String htmlUrl;
    private String sha;
    private String url;

    private GitHubWebhookStatusCommitParentBuilder() {}

    public static GitHubWebhookStatusCommitParentBuilder builder() {
        return new GitHubWebhookStatusCommitParentBuilder();
    }

    public static GitHubWebhookStatusCommitParentBuilder builder(final GitHubWebhookStatusCommitParent from) {
        return new GitHubWebhookStatusCommitParentBuilder()
                .htmlUrl(from.htmlUrl())
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubWebhookStatusCommitParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookStatusCommitParentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookStatusCommitParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookStatusCommitParent build() {
        return new GitHubWebhookStatusCommitParent(htmlUrl, sha, url);
    }
}
