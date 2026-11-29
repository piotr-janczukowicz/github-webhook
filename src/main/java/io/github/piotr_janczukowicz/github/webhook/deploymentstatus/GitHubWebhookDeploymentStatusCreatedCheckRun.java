package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentStatusCreatedCheckRun(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion conclusion,

        String detailsUrl,
        String externalId,
        String headSha,
        String htmlUrl,
        long id,
        String name,
        String nodeId,
        Instant startedAt,
        GitHubWebhookDeploymentStatusCreatedCheckRunStatus status,
        String url) {
    public GitHubWebhookDeploymentStatusCreatedCheckRun {
        requireNonNull(detailsUrl, "detailsUrl");
        requireNonNull(externalId, "externalId");
        requireNonNull(headSha, "headSha");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(startedAt, "startedAt");
        requireNonNull(status, "status");
        requireNonNull(url, "url");
    }
}
