package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeScanningAlertReopenedAlert(
        @Nullable List<GitHubWebhookSimpleUser> assignees,
        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dismissedAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> dismissedBy,

        @Nullable String dismissedComment,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String dismissedReason,
        String htmlUrl,
        @Nullable String instancesUrl,
        @Nullable GitHubWebhookAlertInstance mostRecentInstance,
        int number,
        GitHubWebhookCodeScanningAlertFixedAlertRule rule,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookAlertInstanceState state,
        GitHubWebhookCodeScanningAlertFixedAlertTool tool,

        @Nullable Instant updatedAt,

        String url) {
    public GitHubWebhookCodeScanningAlertReopenedAlert {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(rule, "rule");
        requireNonNull(tool, "tool");
        requireNonNull(url, "url");
    }
}
