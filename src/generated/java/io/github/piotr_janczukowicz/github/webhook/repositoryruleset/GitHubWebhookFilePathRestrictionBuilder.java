package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookFilePathRestrictionBuilder {

    private GitHubWebhookFilePathRestrictionType type;
    private GitHubWebhookFilePathRestrictionParameters parameters;

    private GitHubWebhookFilePathRestrictionBuilder() {}

    public static GitHubWebhookFilePathRestrictionBuilder builder() {
        return new GitHubWebhookFilePathRestrictionBuilder();
    }

    public static GitHubWebhookFilePathRestrictionBuilder builder(final GitHubWebhookFilePathRestriction from) {
        return new GitHubWebhookFilePathRestrictionBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookFilePathRestrictionBuilder type(final GitHubWebhookFilePathRestrictionType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookFilePathRestrictionBuilder parameters(final GitHubWebhookFilePathRestrictionParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookFilePathRestriction build() {
        return new GitHubWebhookFilePathRestriction(type, parameters);
    }
}
