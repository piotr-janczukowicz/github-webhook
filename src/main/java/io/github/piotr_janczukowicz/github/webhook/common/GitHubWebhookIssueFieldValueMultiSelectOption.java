package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookIssueFieldValueMultiSelectOption(long id, String name, String color) {
    public GitHubWebhookIssueFieldValueMultiSelectOption {
        requireNonNull(name, "name");
        requireNonNull(color, "color");
    }
}
