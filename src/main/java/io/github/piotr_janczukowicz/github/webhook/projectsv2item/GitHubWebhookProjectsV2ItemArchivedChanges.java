package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookProjectsV2ItemArchivedChanges(
        @Nullable GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt archivedAt) {}
