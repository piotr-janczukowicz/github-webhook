package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubWebhookProjectsV2SingleSelectOption(
        String id,
        String name,
        @Nullable String color,
        @Nullable String description) implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails {
    public GitHubWebhookProjectsV2SingleSelectOption {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
    }
}
