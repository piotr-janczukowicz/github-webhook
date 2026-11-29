package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeScanningAlertCreatedAlert(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @Nullable String dismissedComment,
        String htmlUrl,
        @Nullable String instancesUrl,
        @Nullable GitHubWebhookAlertInstance mostRecentInstance,
        int number,
        GitHubWebhookCodeScanningAlertFixedAlertRule rule,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCodeScanningAlertCreatedAlertState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCodeScanningAlertFixedAlertTool tool,

        @Nullable Instant updatedAt,

        String url,
        @Nullable List<GitHubWebhookSimpleUser> assignees) {
    public GitHubWebhookCodeScanningAlertCreatedAlert {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(rule, "rule");
        requireNonNull(url, "url");
    }
}
