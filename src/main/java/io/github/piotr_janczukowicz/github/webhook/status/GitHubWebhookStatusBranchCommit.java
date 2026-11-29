package io.github.piotr_janczukowicz.github.webhook.status;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookStatusBranchCommit(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sha,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url) {}
