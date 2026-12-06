package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestStackBaseBuilder {

    private String ref;
    private String sha;

    private GitHubWebhookPullRequestStackBaseBuilder() {}

    public static GitHubWebhookPullRequestStackBaseBuilder builder() {
        return new GitHubWebhookPullRequestStackBaseBuilder();
    }

    public static GitHubWebhookPullRequestStackBaseBuilder builder(final GitHubWebhookPullRequestStackBase from) {
        return new GitHubWebhookPullRequestStackBaseBuilder()
                .ref(from.ref())
                .sha(from.sha());
    }

    public GitHubWebhookPullRequestStackBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestStackBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestStackBase build() {
        return new GitHubWebhookPullRequestStackBase(ref, sha);
    }
}
