package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssueStatus(long id, String name, String category) {
    public GitHubWebhookIssueStatus {
        requireNonNull(name, "name");
        requireNonNull(category, "category");
    }
}
