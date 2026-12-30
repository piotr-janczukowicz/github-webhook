package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookSecretScanningScanCompletedType {
    BACKFILL("backfill"),
    CUSTOM_PATTERN_BACKFILL("custom-pattern-backfill"),
    PATTERN_VERSION_BACKFILL("pattern-version-backfill"),
    GENERIC_SECRETS_BACKFILL("generic-secrets-backfill"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookSecretScanningScanCompletedType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookSecretScanningScanCompletedType.class,
                    GitHubWebhookSecretScanningScanCompletedType::value);

    private final String value;

    GitHubWebhookSecretScanningScanCompletedType(final String value) {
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
    public static GitHubWebhookSecretScanningScanCompletedType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
