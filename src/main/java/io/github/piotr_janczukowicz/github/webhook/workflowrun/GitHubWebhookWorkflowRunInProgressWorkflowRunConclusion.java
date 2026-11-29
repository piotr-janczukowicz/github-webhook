package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion {
    ACTION_REQUIRED("action_required"),
    CANCELLED("cancelled"),
    FAILURE("failure"),
    NEUTRAL("neutral"),
    SKIPPED("skipped"),
    STALE("stale"),
    SUCCESS("success"),
    TIMED_OUT("timed_out"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion.class,
                    GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion::value);

    private final String value;

    GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion(final String value) {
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
    public static GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
