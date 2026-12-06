package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookRepositoryRulesetBuilder {

    private long id;
    private String name;
    private GitHubWebhookRepositoryRulesetTarget target;
    private GitHubWebhookRepositoryRulesetSourceType sourceType;
    private String source;
    private GitHubWebhookRepositoryRulesetEnforcement enforcement;
    private List<GitHubWebhookRepositoryRulesetBypassActor> bypassActors;
    private GitHubWebhookRepositoryRulesetCurrentUserCanBypass currentUserCanBypass;
    private String nodeId;
    private GitHubWebhookRepositoryRulesetLinks links;
    private GitHubWebhookRepositoryRulesetConditions conditions;
    private List<GitHubWebhookRepositoryRulesetRule> rules;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubWebhookRepositoryRulesetBuilder() {}

    public static GitHubWebhookRepositoryRulesetBuilder builder() {
        return new GitHubWebhookRepositoryRulesetBuilder();
    }

    public static GitHubWebhookRepositoryRulesetBuilder builder(final GitHubWebhookRepositoryRuleset from) {
        return new GitHubWebhookRepositoryRulesetBuilder()
                .id(from.id())
                .name(from.name())
                .target(from.target())
                .sourceType(from.sourceType())
                .source(from.source())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .currentUserCanBypass(from.currentUserCanBypass())
                .nodeId(from.nodeId())
                .links(from.links())
                .conditions(from.conditions())
                .rules(from.rules())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookRepositoryRulesetBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder target(final GitHubWebhookRepositoryRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder sourceType(final GitHubWebhookRepositoryRulesetSourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder enforcement(final GitHubWebhookRepositoryRulesetEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder bypassActors(final List<GitHubWebhookRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder currentUserCanBypass(final GitHubWebhookRepositoryRulesetCurrentUserCanBypass currentUserCanBypass) {
        this.currentUserCanBypass = currentUserCanBypass;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder links(final GitHubWebhookRepositoryRulesetLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder conditions(final GitHubWebhookRepositoryRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder rules(final List<GitHubWebhookRepositoryRulesetRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRepositoryRulesetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRepositoryRuleset build() {
        return new GitHubWebhookRepositoryRuleset(id, name, target, sourceType, source, enforcement, bypassActors, currentUserCanBypass, nodeId, links, conditions, rules, createdAt, updatedAt);
    }
}
