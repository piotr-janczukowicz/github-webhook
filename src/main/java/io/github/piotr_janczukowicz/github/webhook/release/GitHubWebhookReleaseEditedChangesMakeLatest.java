package io.github.piotr_janczukowicz.github.webhook.release;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookReleaseEditedChangesMakeLatest(boolean to) {}
