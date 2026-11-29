package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubWebhookProjectsV2IterationSetting(
        String id,
        String title,
        @Nullable String titleHtml,
        @Nullable Double duration,
        @Nullable String startDate,
        @Nullable Boolean completed)
        implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails {
    public GitHubWebhookProjectsV2IterationSetting {
        requireNonNull(id, "id");
        requireNonNull(title, "title");
    }
}
