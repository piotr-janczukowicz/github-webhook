package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory {
    DEFAULT("default"),
    GENERIC("generic"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory.class,
                    GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory::value);

    private final String value;

    GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory(final String value) {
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
    public static GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
