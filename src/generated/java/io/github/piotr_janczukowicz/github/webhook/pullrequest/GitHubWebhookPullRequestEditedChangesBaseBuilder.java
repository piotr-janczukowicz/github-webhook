package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookPullRequestEditedChangesBaseBuilder {

    private GitHubWebhookIssuesEditedChangesBody ref;
    private GitHubWebhookIssuesEditedChangesBody sha;

    private GitHubWebhookPullRequestEditedChangesBaseBuilder() {}

    public static GitHubWebhookPullRequestEditedChangesBaseBuilder builder() {
        return new GitHubWebhookPullRequestEditedChangesBaseBuilder();
    }

    public static GitHubWebhookPullRequestEditedChangesBaseBuilder builder(final GitHubWebhookPullRequestEditedChangesBase from) {
        return new GitHubWebhookPullRequestEditedChangesBaseBuilder()
                .ref(from.ref())
                .sha(from.sha());
    }

    public GitHubWebhookPullRequestEditedChangesBaseBuilder ref(final GitHubWebhookIssuesEditedChangesBody ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookPullRequestEditedChangesBaseBuilder sha(final GitHubWebhookIssuesEditedChangesBody sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookPullRequestEditedChangesBase build() {
        return new GitHubWebhookPullRequestEditedChangesBase(ref, sha);
    }
}
