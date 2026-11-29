package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryTemplateRepositoryPermissions(
        @Nullable Boolean admin,
        @Nullable Boolean maintain,
        @Nullable Boolean push,
        @Nullable Boolean triage,
        @Nullable Boolean pull) {}
