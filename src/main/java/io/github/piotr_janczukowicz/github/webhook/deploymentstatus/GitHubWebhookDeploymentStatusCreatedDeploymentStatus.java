package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentStatusCreatedDeploymentStatus(
        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser creator,
        String deploymentUrl,
        String description,
        String environment,
        @Nullable String environmentUrl,
        long id,
        @Nullable String logUrl,
        String nodeId,
        @Nullable GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp performedViaGithubApp,
        String repositoryUrl,
        String state,
        String targetUrl,

        Instant updatedAt,

        String url) {
    public GitHubWebhookDeploymentStatusCreatedDeploymentStatus {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(deploymentUrl, "deploymentUrl");
        requireNonNull(description, "description");
        requireNonNull(environment, "environment");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(state, "state");
        requireNonNull(targetUrl, "targetUrl");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
