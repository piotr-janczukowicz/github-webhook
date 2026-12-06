package io.github.piotr_janczukowicz.github.webhook.projectcard;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookProjectCardMovedChangesColumnId(long from) {}
