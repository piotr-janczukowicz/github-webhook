package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue(
        @Nullable String fieldNodeId,
        @Nullable String fieldType,
        @Nullable String fieldName,
        @Nullable Integer projectNumber,
        @Nullable GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom from,
        @Nullable GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo to) {}
