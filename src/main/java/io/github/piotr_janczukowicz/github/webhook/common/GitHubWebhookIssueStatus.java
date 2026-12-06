package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookIssueStatus(long id, String name, String category) {
    public GitHubWebhookIssueStatus {
        requireNonNull(name, "name");
        requireNonNull(category, "category");
    }
}
