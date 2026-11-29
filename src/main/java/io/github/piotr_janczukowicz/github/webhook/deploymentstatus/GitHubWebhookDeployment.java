package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeployment(
        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser creator,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String environment,
        long id,
        String nodeId,
        String originalEnvironment,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDeploymentPayload payload,
        @Nullable GitHubWebhookApp performedViaGithubApp,
        @Nullable Boolean productionEnvironment,
        String ref,
        String repositoryUrl,
        String sha,
        String statusesUrl,
        String task,
        @Nullable Boolean transientEnvironment,

        Instant updatedAt,

        String url) {
    public GitHubWebhookDeployment {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(environment, "environment");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(originalEnvironment, "originalEnvironment");
        requireNonNull(ref, "ref");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(sha, "sha");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(task, "task");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
