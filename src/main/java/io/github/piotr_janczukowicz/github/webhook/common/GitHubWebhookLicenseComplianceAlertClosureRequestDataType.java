package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
public enum GitHubWebhookLicenseComplianceAlertClosureRequestDataType {
    LICENSE_COMPLIANCE_DISMISSAL("license_compliance_dismissal"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookLicenseComplianceAlertClosureRequestDataType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookLicenseComplianceAlertClosureRequestDataType.class,
                    GitHubWebhookLicenseComplianceAlertClosureRequestDataType::value);

    private final String value;

    GitHubWebhookLicenseComplianceAlertClosureRequestDataType(final String value) {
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
    public static GitHubWebhookLicenseComplianceAlertClosureRequestDataType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
