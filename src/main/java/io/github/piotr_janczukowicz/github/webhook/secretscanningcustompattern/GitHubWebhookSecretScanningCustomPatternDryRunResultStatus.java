package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public enum GitHubWebhookSecretScanningCustomPatternDryRunResultStatus {
    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    FAILED("failed"),
    CANCELLED("cancelled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookSecretScanningCustomPatternDryRunResultStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookSecretScanningCustomPatternDryRunResultStatus.class,
                    GitHubWebhookSecretScanningCustomPatternDryRunResultStatus::value);

    private final String value;

    GitHubWebhookSecretScanningCustomPatternDryRunResultStatus(final String value) {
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
    public static GitHubWebhookSecretScanningCustomPatternDryRunResultStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
