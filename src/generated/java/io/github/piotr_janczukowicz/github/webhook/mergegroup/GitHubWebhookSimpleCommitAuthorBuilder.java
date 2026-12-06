package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSimpleCommitAuthorBuilder {

    private String name;
    private String email;

    private GitHubWebhookSimpleCommitAuthorBuilder() {}

    public static GitHubWebhookSimpleCommitAuthorBuilder builder() {
        return new GitHubWebhookSimpleCommitAuthorBuilder();
    }

    public static GitHubWebhookSimpleCommitAuthorBuilder builder(final GitHubWebhookSimpleCommitAuthor from) {
        return new GitHubWebhookSimpleCommitAuthorBuilder()
                .name(from.name())
                .email(from.email());
    }

    public GitHubWebhookSimpleCommitAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSimpleCommitAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookSimpleCommitAuthor build() {
        return new GitHubWebhookSimpleCommitAuthor(name, email);
    }
}
