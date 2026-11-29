package io.github.piotr_janczukowicz.github.webhook.checksuite;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCheckSuiteCompletedCheckSuite(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String after,
        GitHubWebhookApp app,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String before,
        String checkRunsUrl,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion conclusion,

        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String headBranch,
        GitHubWebhookSimpleCommit headCommit,
        String headSha,
        long id,
        int latestCheckRunsCount,
        String nodeId,
        List<GitHubWebhookCheckRunPullRequest> pullRequests,
        @Nullable Boolean rerequestable,
        @Nullable Boolean runsRerequestable,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCheckSuiteCompletedCheckSuiteStatus status,
        Instant updatedAt,
        String url) {
    public GitHubWebhookCheckSuiteCompletedCheckSuite {
        requireNonNull(app, "app");
        requireNonNull(checkRunsUrl, "checkRunsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(headCommit, "headCommit");
        requireNonNull(headSha, "headSha");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(pullRequests, "pullRequests");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
