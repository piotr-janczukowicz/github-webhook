package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeScanningAlertClosedByUserAlert(
        @Nullable List<GitHubWebhookSimpleUser> assignees,
        Instant createdAt,
        Instant dismissedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser dismissedBy,
        @Nullable String dismissedComment,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason,

        String htmlUrl,
        @Nullable GitHubWebhookAlertInstance mostRecentInstance,
        int number,
        GitHubWebhookCodeScanningAlertFixedAlertRule rule,
        GitHubWebhookCodeScanningAlertClosedByUserAlertState state,
        GitHubWebhookCodeScanningAlertFixedAlertTool tool,
        String url,
        @Nullable GitHubWebhookUser dismissalApprovedBy) {
    public GitHubWebhookCodeScanningAlertClosedByUserAlert {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(dismissedAt, "dismissedAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(rule, "rule");
        requireNonNull(state, "state");
        requireNonNull(tool, "tool");
        requireNonNull(url, "url");
    }
}
