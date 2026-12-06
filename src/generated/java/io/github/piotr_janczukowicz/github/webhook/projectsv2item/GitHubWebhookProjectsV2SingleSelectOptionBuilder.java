package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectsV2SingleSelectOptionBuilder {

    private String id;
    private String name;
    private String color;
    private String description;

    private GitHubWebhookProjectsV2SingleSelectOptionBuilder() {}

    public static GitHubWebhookProjectsV2SingleSelectOptionBuilder builder() {
        return new GitHubWebhookProjectsV2SingleSelectOptionBuilder();
    }

    public static GitHubWebhookProjectsV2SingleSelectOptionBuilder builder(final GitHubWebhookProjectsV2SingleSelectOption from) {
        return new GitHubWebhookProjectsV2SingleSelectOptionBuilder()
                .id(from.id())
                .name(from.name())
                .color(from.color())
                .description(from.description());
    }

    public GitHubWebhookProjectsV2SingleSelectOptionBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookProjectsV2SingleSelectOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookProjectsV2SingleSelectOptionBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookProjectsV2SingleSelectOptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookProjectsV2SingleSelectOption build() {
        return new GitHubWebhookProjectsV2SingleSelectOption(id, name, color, description);
    }
}
