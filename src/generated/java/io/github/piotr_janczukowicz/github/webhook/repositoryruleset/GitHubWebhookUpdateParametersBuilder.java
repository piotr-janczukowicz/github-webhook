package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookUpdateParametersBuilder {

    private boolean updateAllowsFetchAndMerge;

    private GitHubWebhookUpdateParametersBuilder() {}

    public static GitHubWebhookUpdateParametersBuilder builder() {
        return new GitHubWebhookUpdateParametersBuilder();
    }

    public static GitHubWebhookUpdateParametersBuilder builder(final GitHubWebhookUpdateParameters from) {
        return new GitHubWebhookUpdateParametersBuilder()
                .updateAllowsFetchAndMerge(from.updateAllowsFetchAndMerge());
    }

    public GitHubWebhookUpdateParametersBuilder updateAllowsFetchAndMerge(final boolean updateAllowsFetchAndMerge) {
        this.updateAllowsFetchAndMerge = updateAllowsFetchAndMerge;
        return this;
    }

    public GitHubWebhookUpdateParameters build() {
        return new GitHubWebhookUpdateParameters(updateAllowsFetchAndMerge);
    }
}
