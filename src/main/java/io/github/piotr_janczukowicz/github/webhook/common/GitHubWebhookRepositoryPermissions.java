package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRepositoryPermissions(
        boolean admin,
        boolean pull,
        @Nullable Boolean triage,
        boolean push,
        @Nullable Boolean maintain) {}
