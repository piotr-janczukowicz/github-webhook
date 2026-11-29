package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookOptionsReviewerReviewerType {
    TEAM("TEAM"),
    ROLE("ROLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookOptionsReviewerReviewerType> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookOptionsReviewerReviewerType.class, GitHubWebhookOptionsReviewerReviewerType::value);

    private final String value;

    GitHubWebhookOptionsReviewerReviewerType(final String value) {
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
    public static GitHubWebhookOptionsReviewerReviewerType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
