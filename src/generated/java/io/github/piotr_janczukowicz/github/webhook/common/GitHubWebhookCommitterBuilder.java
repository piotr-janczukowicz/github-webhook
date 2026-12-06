package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookCommitterBuilder {

    private Instant date;
    private String email;
    private String name;
    private String username;

    private GitHubWebhookCommitterBuilder() {}

    public static GitHubWebhookCommitterBuilder builder() {
        return new GitHubWebhookCommitterBuilder();
    }

    public static GitHubWebhookCommitterBuilder builder(final GitHubWebhookCommitter from) {
        return new GitHubWebhookCommitterBuilder()
                .date(from.date())
                .email(from.email())
                .name(from.name())
                .username(from.username());
    }

    public GitHubWebhookCommitterBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubWebhookCommitterBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubWebhookCommitterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCommitterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubWebhookCommitter build() {
        return new GitHubWebhookCommitter(date, email, name, username);
    }
}
