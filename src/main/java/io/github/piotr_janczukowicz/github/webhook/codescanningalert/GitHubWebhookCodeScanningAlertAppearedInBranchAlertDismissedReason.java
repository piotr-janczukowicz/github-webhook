package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason {
    FALSE_POSITIVE("false positive"),
    WON_T_FIX("won't fix"),
    USED_IN_TESTS("used in tests"),
    MITIGATED("mitigated"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason>
            VALUE_INDEX = EnumUtils.index(
                    GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.class,
                    GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason::value);

    private final String value;

    GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason(final String value) {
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
    public static GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
