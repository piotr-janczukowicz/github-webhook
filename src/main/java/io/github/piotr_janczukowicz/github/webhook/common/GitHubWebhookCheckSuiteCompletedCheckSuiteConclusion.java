package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion {
    SUCCESS("success"),
    FAILURE("failure"),
    NEUTRAL("neutral"),
    CANCELLED("cancelled"),
    TIMED_OUT("timed_out"),
    ACTION_REQUIRED("action_required"),
    STALE("stale"),
    SKIPPED("skipped"),
    STARTUP_FAILURE("startup_failure"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion.class,
                    GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion::value);

    private final String value;

    GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion(final String value) {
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
    public static GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
