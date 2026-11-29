package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubWebhookProjectsV2ItemEditedChangesFieldValue(
        GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue fieldValue)
        implements GitHubWebhookProjectsV2ItemEditedChanges {
    public GitHubWebhookProjectsV2ItemEditedChangesFieldValue {
        requireNonNull(fieldValue, "fieldValue");
    }
}
