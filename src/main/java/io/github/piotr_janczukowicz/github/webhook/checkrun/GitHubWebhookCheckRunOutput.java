package io.github.piotr_janczukowicz.github.webhook.checkrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCheckRunOutput(
        int annotationsCount,
        String annotationsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String summary,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String text,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String title) {
    public GitHubWebhookCheckRunOutput {
        requireNonNull(annotationsUrl, "annotationsUrl");
    }
}
