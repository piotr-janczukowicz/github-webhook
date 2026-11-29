package io.github.piotr_janczukowicz.github.webhook.checkrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookGitHubApp;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCheckRun(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookGitHubApp app,
        GitHubWebhookCheckRunCheckSuite checkSuite,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCheckRunConclusion conclusion,
        @Nullable GitHubWebhookDeployment deployment,
        String detailsUrl,
        String externalId,
        String headSha,
        String htmlUrl,
        long id,
        String name,
        String nodeId,
        GitHubWebhookCheckRunOutput output,
        List<GitHubWebhookCheckRunPullRequest> pullRequests,
        Instant startedAt,
        GitHubWebhookCheckRunStatus status,
        String url) {
    public GitHubWebhookCheckRun {
        requireNonNull(checkSuite, "checkSuite");
        requireNonNull(detailsUrl, "detailsUrl");
        requireNonNull(externalId, "externalId");
        requireNonNull(headSha, "headSha");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(output, "output");
        requireNonNull(pullRequests, "pullRequests");
        requireNonNull(startedAt, "startedAt");
        requireNonNull(status, "status");
        requireNonNull(url, "url");
    }
}
