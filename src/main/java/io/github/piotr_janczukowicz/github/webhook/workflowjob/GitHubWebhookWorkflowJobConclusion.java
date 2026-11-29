package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookWorkflowJobConclusion {
    SUCCESS("success"),
    FAILURE("failure"),
    SKIPPED("skipped"),
    CANCELLED("cancelled"),
    ACTION_REQUIRED("action_required"),
    NEUTRAL("neutral"),
    TIMED_OUT("timed_out"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookWorkflowJobConclusion> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookWorkflowJobConclusion.class, GitHubWebhookWorkflowJobConclusion::value);

    private final String value;

    GitHubWebhookWorkflowJobConclusion(final String value) {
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
    public static GitHubWebhookWorkflowJobConclusion of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
