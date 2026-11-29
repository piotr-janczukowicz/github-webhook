package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCommitterEmailPatternType {
    COMMITTER_EMAIL_PATTERN("committer_email_pattern"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCommitterEmailPatternType> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookCommitterEmailPatternType.class, GitHubWebhookCommitterEmailPatternType::value);

    private final String value;

    GitHubWebhookCommitterEmailPatternType(final String value) {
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
    public static GitHubWebhookCommitterEmailPatternType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
