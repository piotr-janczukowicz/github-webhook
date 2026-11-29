package io.github.piotr_janczukowicz.github.webhook.checksuite;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCheckSuiteRequestedCheckSuiteStatus {
    REQUESTED("requested"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    QUEUED("queued"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCheckSuiteRequestedCheckSuiteStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.class,
                    GitHubWebhookCheckSuiteRequestedCheckSuiteStatus::value);

    private final String value;

    GitHubWebhookCheckSuiteRequestedCheckSuiteStatus(final String value) {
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
    public static GitHubWebhookCheckSuiteRequestedCheckSuiteStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
