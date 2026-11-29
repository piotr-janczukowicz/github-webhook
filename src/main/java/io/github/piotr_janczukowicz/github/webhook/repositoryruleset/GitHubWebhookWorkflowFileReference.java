package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookWorkflowFileReference(
        String path,
        @Nullable String ref,
        long repositoryId,
        @Nullable String sha) {
    public GitHubWebhookWorkflowFileReference {
        requireNonNull(path, "path");
    }
}
