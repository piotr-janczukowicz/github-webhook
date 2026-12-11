package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public record GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus(
        long dryRunId,
        GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus status,
        int totalRepos,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant startedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant finishedAt,
        List<GitHubWebhookSecretScanningCustomPatternDryRunResult> patterns) {
    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus {
        requireNonNull(status, "status");
        requireNonNull(patterns, "patterns");
    }
}
