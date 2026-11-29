package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCodeScanningAlertReopenedByUserAlertState {
    OPEN("open"),
    FIXED("fixed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCodeScanningAlertReopenedByUserAlertState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookCodeScanningAlertReopenedByUserAlertState.class,
                    GitHubWebhookCodeScanningAlertReopenedByUserAlertState::value);

    private final String value;

    GitHubWebhookCodeScanningAlertReopenedByUserAlertState(final String value) {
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
    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
