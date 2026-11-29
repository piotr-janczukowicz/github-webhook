package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCodeQualityParametersSeverity {
    ERRORS("errors"),
    WARNINGS("warnings"),
    NOTES("notes"),
    ALL("all"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCodeQualityParametersSeverity> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookCodeQualityParametersSeverity.class, GitHubWebhookCodeQualityParametersSeverity::value);

    private final String value;

    GitHubWebhookCodeQualityParametersSeverity(final String value) {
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
    public static GitHubWebhookCodeQualityParametersSeverity of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
