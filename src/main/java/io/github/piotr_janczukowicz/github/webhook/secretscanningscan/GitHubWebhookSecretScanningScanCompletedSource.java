package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookSecretScanningScanCompletedSource {
    GIT("git"),
    ISSUES("issues"),
    PULL_REQUESTS("pull-requests"),
    DISCUSSIONS("discussions"),
    WIKI("wiki"),
    MIXED("mixed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookSecretScanningScanCompletedSource> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookSecretScanningScanCompletedSource.class,
                    GitHubWebhookSecretScanningScanCompletedSource::value);

    private final String value;

    GitHubWebhookSecretScanningScanCompletedSource(final String value) {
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
    public static GitHubWebhookSecretScanningScanCompletedSource of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
