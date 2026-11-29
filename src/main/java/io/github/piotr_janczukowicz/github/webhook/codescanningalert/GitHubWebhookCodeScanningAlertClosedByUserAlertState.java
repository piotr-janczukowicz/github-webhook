package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCodeScanningAlertClosedByUserAlertState {
    DISMISSED("dismissed"),
    FIXED("fixed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCodeScanningAlertClosedByUserAlertState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookCodeScanningAlertClosedByUserAlertState.class,
                    GitHubWebhookCodeScanningAlertClosedByUserAlertState::value);

    private final String value;

    GitHubWebhookCodeScanningAlertClosedByUserAlertState(final String value) {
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
    public static GitHubWebhookCodeScanningAlertClosedByUserAlertState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
