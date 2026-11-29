package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDependabotAlertFixedAlert(
        int number,
        GitHubWebhookDependabotAlertFixedAlertState state,
        GitHubWebhookDependabotAlertFixedAlertDependency dependency,
        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory securityAdvisory,
        GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability securityVulnerability,
        String url,
        String htmlUrl,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dismissedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser dismissedBy,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDependabotAlertFixedAlertDismissedReason dismissedReason,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String dismissedComment,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant fixedAt,
        @Nullable Instant autoDismissedAt,
        @Nullable GitHubWebhookDependabotAlertDismissalRequest dismissalRequest,
        @Nullable List<GitHubWebhookSimpleUser> assignees,
        @Nullable GitHubWebhookDependabotAlertFixedAlertReachability reachability) {
    public GitHubWebhookDependabotAlertFixedAlert {
        requireNonNull(state, "state");
        requireNonNull(dependency, "dependency");
        requireNonNull(securityAdvisory, "securityAdvisory");
        requireNonNull(securityVulnerability, "securityVulnerability");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
