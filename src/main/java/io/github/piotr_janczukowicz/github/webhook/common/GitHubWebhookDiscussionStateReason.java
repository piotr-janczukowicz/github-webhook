package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookDiscussionStateReason {
    RESOLVED("resolved"),
    OUTDATED("outdated"),
    DUPLICATE("duplicate"),
    REOPENED("reopened"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookDiscussionStateReason> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookDiscussionStateReason.class, GitHubWebhookDiscussionStateReason::value);

    private final String value;

    GitHubWebhookDiscussionStateReason(final String value) {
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
    public static GitHubWebhookDiscussionStateReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
