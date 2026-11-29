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
public record GitHubWebhookCodeScanningAlertAppearedInBranchAlert(
        @Nullable List<GitHubWebhookSimpleUser> assignees,
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dismissedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser dismissedBy,
        @Nullable String dismissedComment,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason,

        String htmlUrl,
        @Nullable GitHubWebhookAlertInstance mostRecentInstance,
        int number,
        GitHubWebhookCodeScanningAlertReopenedByUserAlertRule rule,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookAlertInstanceState state,
        GitHubWebhookCodeScanningAlertReopenedByUserAlertTool tool,
        String url) {
    public GitHubWebhookCodeScanningAlertAppearedInBranchAlert {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(rule, "rule");
        requireNonNull(tool, "tool");
        requireNonNull(url, "url");
    }
}
