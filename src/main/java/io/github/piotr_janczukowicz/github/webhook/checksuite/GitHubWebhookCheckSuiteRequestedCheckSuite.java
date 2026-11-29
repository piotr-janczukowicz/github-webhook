package io.github.piotr_janczukowicz.github.webhook.checksuite;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleCommit;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCheckSuiteRequestedCheckSuite(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String after,
        GitHubWebhookCheckSuiteRequestedCheckSuiteApp app,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String before,
        String checkRunsUrl,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion conclusion,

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
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCheckSuiteRequestedCheckSuiteStatus status,
        Instant updatedAt,
        String url) {
    public GitHubWebhookCheckSuiteRequestedCheckSuite {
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
