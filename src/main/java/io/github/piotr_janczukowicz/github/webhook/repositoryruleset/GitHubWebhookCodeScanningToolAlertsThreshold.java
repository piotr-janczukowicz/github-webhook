package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCodeScanningToolAlertsThreshold {
    NONE("none"),
    ERRORS("errors"),
    ERRORS_AND_WARNINGS("errors_and_warnings"),
    ALL("all"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCodeScanningToolAlertsThreshold> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookCodeScanningToolAlertsThreshold.class,
                    GitHubWebhookCodeScanningToolAlertsThreshold::value);

    private final String value;

    GitHubWebhookCodeScanningToolAlertsThreshold(final String value) {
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
    public static GitHubWebhookCodeScanningToolAlertsThreshold of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
