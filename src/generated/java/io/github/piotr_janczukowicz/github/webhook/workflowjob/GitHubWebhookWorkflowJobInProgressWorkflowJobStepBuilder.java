package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder {

    private Instant completedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion;
    private String name;
    private int number;
    private Instant startedAt;
    private GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus status;

    private GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder() {}

    public static GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder builder() {
        return new GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder();
    }

    public static GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder builder(final GitHubWebhookWorkflowJobInProgressWorkflowJobStep from) {
        return new GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder()
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .name(from.name())
                .number(from.number())
                .startedAt(from.startedAt())
                .status(from.status());
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder conclusion(final GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder status(final GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressWorkflowJobStep build() {
        return new GitHubWebhookWorkflowJobInProgressWorkflowJobStep(completedAt, conclusion, name, number, startedAt, status);
    }
}
