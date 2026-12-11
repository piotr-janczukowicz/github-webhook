package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder {

    private long dryRunId;
    private GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus status;
    private int totalRepos;
    private Instant startedAt;
    private Instant finishedAt;
    private List<GitHubWebhookSecretScanningCustomPatternDryRunResult> patterns;

    private GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder() {}

    public static GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder builder() {
        return new GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder();
    }

    public static GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder builder(final GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus from) {
        return new GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder()
                .dryRunId(from.dryRunId())
                .status(from.status())
                .totalRepos(from.totalRepos())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .patterns(from.patterns());
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder status(final GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder totalRepos(final int totalRepos) {
        this.totalRepos = totalRepos;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusBuilder patterns(final List<GitHubWebhookSecretScanningCustomPatternDryRunResult> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus build() {
        return new GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus(dryRunId, status, totalRepos, startedAt, finishedAt, patterns);
    }
}
