package io.github.piotr_janczukowicz.github.webhook.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookIssuesFieldAddedIssueField(
        long id, String name, GitHubWebhookIssuesFieldAddedIssueFieldFieldType fieldType) {
    public GitHubWebhookIssuesFieldAddedIssueField {
        requireNonNull(name, "name");
        requireNonNull(fieldType, "fieldType");
    }
}
