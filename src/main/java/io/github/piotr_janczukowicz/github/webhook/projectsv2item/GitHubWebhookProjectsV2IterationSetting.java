package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookProjectsV2IterationSetting(
        String id,
        String title,
        @Nullable String titleHtml,
        @Nullable Double duration,

        @Nullable LocalDate startDate,
        @Nullable Boolean completed)
        implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails {
    public GitHubWebhookProjectsV2IterationSetting {
        requireNonNull(id, "id");
        requireNonNull(title, "title");
    }
}
