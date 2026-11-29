package io.github.piotr_janczukowicz.github.webhook.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValueValue;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookIssuesFieldAddedIssueFieldValue(
        long id,
        @Nullable GitHubWebhookIssueFieldValueValue value,
        @Nullable Long valueId,
        @Nullable GitHubWebhookIssuesFieldAddedIssueFieldValueOption option,
        @Nullable List<Long> valueIds,
        @Nullable List<GitHubWebhookIssuesFieldAddedIssueFieldValueOption> options) {}
