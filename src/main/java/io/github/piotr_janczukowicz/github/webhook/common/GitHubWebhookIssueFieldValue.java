package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookIssueFieldValue(
        long issueFieldId,
        @Nullable String issueFieldName,
        String nodeId,
        GitHubWebhookIssueFieldValueDataType dataType,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueFieldValueValue value,
        @Nullable GitHubWebhookIssueFieldValueMultiSelectOption singleSelectOption,
        @Nullable List<GitHubWebhookIssueFieldValueMultiSelectOption> multiSelectOptions) {
    public GitHubWebhookIssueFieldValue {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(dataType, "dataType");
    }
}
