package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder {

    private Instant completedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion;
    private String name;
    private int number;
    private Instant startedAt;
    private GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus status;

    private GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder() {}

    public static GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder builder() {
        return new GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder();
    }

    public static GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder builder(final GitHubWebhookWorkflowJobWaitingWorkflowJobStep from) {
        return new GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder()
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .name(from.name())
                .number(from.number())
                .startedAt(from.startedAt())
                .status(from.status());
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder conclusion(final GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder status(final GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingWorkflowJobStep build() {
        return new GitHubWebhookWorkflowJobWaitingWorkflowJobStep(completedAt, conclusion, name, number, startedAt, status);
    }
}
