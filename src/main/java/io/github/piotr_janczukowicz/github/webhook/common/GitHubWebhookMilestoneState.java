package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookMilestoneState {
    OPEN("open"),
    CLOSED("closed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookMilestoneState> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookMilestoneState.class, GitHubWebhookMilestoneState::value);

    private final String value;

    GitHubWebhookMilestoneState(final String value) {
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
    public static GitHubWebhookMilestoneState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
