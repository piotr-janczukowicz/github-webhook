package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookActorBuilder {

    private long id;
    private GitHubWebhookActorType type;

    private GitHubWebhookActorBuilder() {}

    public static GitHubWebhookActorBuilder builder() {
        return new GitHubWebhookActorBuilder();
    }

    public static GitHubWebhookActorBuilder builder(final GitHubWebhookActor from) {
        return new GitHubWebhookActorBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubWebhookActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookActorBuilder type(final GitHubWebhookActorType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookActor build() {
        return new GitHubWebhookActor(id, type);
    }
}
