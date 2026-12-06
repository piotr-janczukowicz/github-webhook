package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder {

    private Instant completedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion;
    private String name;
    private int number;
    private Instant startedAt;
    private GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus status;

    private GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder() {}

    public static GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder builder() {
        return new GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder();
    }

    public static GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder builder(final GitHubWebhookWorkflowJobQueuedWorkflowJobStep from) {
        return new GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder()
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .name(from.name())
                .number(from.number())
                .startedAt(from.startedAt())
                .status(from.status());
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder conclusion(final GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder status(final GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedWorkflowJobStep build() {
        return new GitHubWebhookWorkflowJobQueuedWorkflowJobStep(completedAt, conclusion, name, number, startedAt, status);
    }
}
