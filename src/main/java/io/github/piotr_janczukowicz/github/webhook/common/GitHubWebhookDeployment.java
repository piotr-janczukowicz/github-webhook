package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeployment(
        String url,
        long id,
        String nodeId,
        String sha,
        String ref,
        String task,
        GitHubWebhookDeploymentPayload payload,
        @Nullable String originalEnvironment,
        String environment,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser creator,
        Instant createdAt,
        Instant updatedAt,
        String statusesUrl,
        String repositoryUrl,
        @Nullable Boolean transientEnvironment,
        @Nullable Boolean productionEnvironment,
        @Nullable GitHubWebhookGitHubApp performedViaGithubApp) {
    public GitHubWebhookDeployment {
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(sha, "sha");
        requireNonNull(ref, "ref");
        requireNonNull(task, "task");
        requireNonNull(payload, "payload");
        requireNonNull(environment, "environment");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(repositoryUrl, "repositoryUrl");
    }
}
