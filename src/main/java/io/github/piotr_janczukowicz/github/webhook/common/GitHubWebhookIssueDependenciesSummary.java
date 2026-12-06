package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookIssueDependenciesSummary(
        int blockedBy, int blocking, int totalBlockedBy, int totalBlocking) {}
