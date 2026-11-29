package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus {
    COMPLETED("completed"),
    IN_PROGRESS("in_progress"),
    QUEUED("queued"),
    PENDING("pending"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus.class,
                    GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus::value);

    private final String value;

    GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
