package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRulesetBypassActorBuilder {

    private Long actorId;
    private GitHubWebhookRepositoryRulesetBypassActorActorType actorType;
    private GitHubWebhookRepositoryRulesetBypassActorBypassMode bypassMode;

    private GitHubWebhookRepositoryRulesetBypassActorBuilder() {}

    public static GitHubWebhookRepositoryRulesetBypassActorBuilder builder() {
        return new GitHubWebhookRepositoryRulesetBypassActorBuilder();
    }

    public static GitHubWebhookRepositoryRulesetBypassActorBuilder builder(final GitHubWebhookRepositoryRulesetBypassActor from) {
        return new GitHubWebhookRepositoryRulesetBypassActorBuilder()
                .actorId(from.actorId())
                .actorType(from.actorType())
                .bypassMode(from.bypassMode());
    }

    public GitHubWebhookRepositoryRulesetBypassActorBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBypassActorBuilder actorType(final GitHubWebhookRepositoryRulesetBypassActorActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBypassActorBuilder bypassMode(final GitHubWebhookRepositoryRulesetBypassActorBypassMode bypassMode) {
        this.bypassMode = bypassMode;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBypassActor build() {
        return new GitHubWebhookRepositoryRulesetBypassActor(actorId, actorType, bypassMode);
    }
}
