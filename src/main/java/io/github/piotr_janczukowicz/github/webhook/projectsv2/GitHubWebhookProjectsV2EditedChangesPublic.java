package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookProjectsV2EditedChangesPublic(
        @Nullable Boolean from, @Nullable Boolean to) {}
