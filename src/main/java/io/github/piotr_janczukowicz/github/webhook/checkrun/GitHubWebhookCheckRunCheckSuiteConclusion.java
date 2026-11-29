package io.github.piotr_janczukowicz.github.webhook.checkrun;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCheckRunCheckSuiteConclusion {
    SUCCESS("success"),
    FAILURE("failure"),
    NEUTRAL("neutral"),
    CANCELLED("cancelled"),
    SKIPPED("skipped"),
    TIMED_OUT("timed_out"),
    ACTION_REQUIRED("action_required"),
    STALE("stale"),
    STARTUP_FAILURE("startup_failure"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCheckRunCheckSuiteConclusion> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookCheckRunCheckSuiteConclusion.class, GitHubWebhookCheckRunCheckSuiteConclusion::value);

    private final String value;

    GitHubWebhookCheckRunCheckSuiteConclusion(final String value) {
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
    public static GitHubWebhookCheckRunCheckSuiteConclusion of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
