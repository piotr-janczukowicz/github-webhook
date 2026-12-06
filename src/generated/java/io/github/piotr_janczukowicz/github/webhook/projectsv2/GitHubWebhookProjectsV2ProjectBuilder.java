package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdate;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectsV2ProjectBuilder {

    private long id;
    private String nodeId;
    private GitHubWebhookSimpleUser owner;
    private GitHubWebhookSimpleUser creator;
    private String title;
    private String description;
    private boolean isPublic;
    private Instant closedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private int number;
    private String shortDescription;
    private Instant deletedAt;
    private GitHubWebhookSimpleUser deletedBy;
    private GitHubWebhookMilestoneState state;
    private GitHubWebhookProjectsV2StatusUpdate latestStatusUpdate;
    private Boolean isTemplate;

    private GitHubWebhookProjectsV2ProjectBuilder() {}

    public static GitHubWebhookProjectsV2ProjectBuilder builder() {
        return new GitHubWebhookProjectsV2ProjectBuilder();
    }

    public static GitHubWebhookProjectsV2ProjectBuilder builder(final GitHubWebhookProjectsV2Project from) {
        return new GitHubWebhookProjectsV2ProjectBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .owner(from.owner())
                .creator(from.creator())
                .title(from.title())
                .description(from.description())
                .isPublic(from.isPublic())
                .closedAt(from.closedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .number(from.number())
                .shortDescription(from.shortDescription())
                .deletedAt(from.deletedAt())
                .deletedBy(from.deletedBy())
                .state(from.state())
                .latestStatusUpdate(from.latestStatusUpdate())
                .isTemplate(from.isTemplate());
    }

    public GitHubWebhookProjectsV2ProjectBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder creator(final GitHubWebhookSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder shortDescription(final String shortDescription) {
        this.shortDescription = shortDescription;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder deletedAt(final Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder deletedBy(final GitHubWebhookSimpleUser deletedBy) {
        this.deletedBy = deletedBy;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder latestStatusUpdate(final GitHubWebhookProjectsV2StatusUpdate latestStatusUpdate) {
        this.latestStatusUpdate = latestStatusUpdate;
        return this;
    }

    public GitHubWebhookProjectsV2ProjectBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookProjectsV2Project build() {
        return new GitHubWebhookProjectsV2Project(id, nodeId, owner, creator, title, description, isPublic, closedAt, createdAt, updatedAt, number, shortDescription, deletedAt, deletedBy, state, latestStatusUpdate, isTemplate);
    }
}
