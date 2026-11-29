package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookProjectsV2ItemEditedChangesFieldValue.class),
    @JsonSubTypes.Type(GitHubWebhookProjectsV2ItemEditedChangesBody.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubWebhookProjectsV2ItemEditedChangesUnknown.class)
public sealed interface GitHubWebhookProjectsV2ItemEditedChanges
        permits GitHubWebhookProjectsV2ItemEditedChangesFieldValue,
                GitHubWebhookProjectsV2ItemEditedChangesBody,
                GitHubWebhookProjectsV2ItemEditedChangesUnknown {}
