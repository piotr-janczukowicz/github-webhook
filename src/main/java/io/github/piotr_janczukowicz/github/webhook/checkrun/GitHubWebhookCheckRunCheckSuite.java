package io.github.piotr_janczukowicz.github.webhook.checkrun;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIntegration;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookCheckRunCheckSuite(
        @Nullable String after,
        @Nullable GitHubWebhookIntegration app,
        @Nullable String before,
        @Nullable GitHubWebhookCheckRunCheckSuiteConclusion conclusion,
        @Nullable Instant createdAt,
        @Nullable String headBranch,
        @Nullable String headSha,
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable List<GitHubWebhookCheckRunPullRequest> pullRequests,
        @Nullable GitHubWebhookMinimalRepository repository,
        @Nullable GitHubWebhookCheckRunCheckSuiteStatus status,
        @Nullable Instant updatedAt,
        @Nullable String url) {}
