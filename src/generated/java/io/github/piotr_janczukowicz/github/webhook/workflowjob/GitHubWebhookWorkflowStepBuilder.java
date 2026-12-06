package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookWorkflowStepBuilder {

    private Instant completedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion;
    private String name;
    private int number;
    private Instant startedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStatus status;

    private GitHubWebhookWorkflowStepBuilder() {}

    public static GitHubWebhookWorkflowStepBuilder builder() {
        return new GitHubWebhookWorkflowStepBuilder();
    }

    public static GitHubWebhookWorkflowStepBuilder builder(final GitHubWebhookWorkflowStep from) {
        return new GitHubWebhookWorkflowStepBuilder()
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .name(from.name())
                .number(from.number())
                .startedAt(from.startedAt())
                .status(from.status());
    }

    public GitHubWebhookWorkflowStepBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowStepBuilder conclusion(final GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowStepBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookWorkflowStepBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowStepBuilder status(final GitHubWebhookWorkflowJobInProgressWorkflowJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowStep build() {
        return new GitHubWebhookWorkflowStep(completedAt, conclusion, name, number, startedAt, status);
    }
}
