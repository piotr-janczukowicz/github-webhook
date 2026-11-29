package io.github.piotr_janczukowicz.github.webhook.projectcard;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectCardMovedChangesColumnId(long from) {}
