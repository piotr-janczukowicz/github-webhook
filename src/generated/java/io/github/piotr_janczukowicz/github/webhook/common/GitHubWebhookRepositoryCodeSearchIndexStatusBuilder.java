package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryCodeSearchIndexStatusBuilder {

    private Boolean lexicalSearchOk;
    private String lexicalCommitSha;

    private GitHubWebhookRepositoryCodeSearchIndexStatusBuilder() {}

    public static GitHubWebhookRepositoryCodeSearchIndexStatusBuilder builder() {
        return new GitHubWebhookRepositoryCodeSearchIndexStatusBuilder();
    }

    public static GitHubWebhookRepositoryCodeSearchIndexStatusBuilder builder(final GitHubWebhookRepositoryCodeSearchIndexStatus from) {
        return new GitHubWebhookRepositoryCodeSearchIndexStatusBuilder()
                .lexicalSearchOk(from.lexicalSearchOk())
                .lexicalCommitSha(from.lexicalCommitSha());
    }

    public GitHubWebhookRepositoryCodeSearchIndexStatusBuilder lexicalSearchOk(final Boolean lexicalSearchOk) {
        this.lexicalSearchOk = lexicalSearchOk;
        return this;
    }

    public GitHubWebhookRepositoryCodeSearchIndexStatusBuilder lexicalCommitSha(final String lexicalCommitSha) {
        this.lexicalCommitSha = lexicalCommitSha;
        return this;
    }

    public GitHubWebhookRepositoryCodeSearchIndexStatus build() {
        return new GitHubWebhookRepositoryCodeSearchIndexStatus(lexicalSearchOk, lexicalCommitSha);
    }
}
