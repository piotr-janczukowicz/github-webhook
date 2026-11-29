package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
public enum GitHubWebhookExemptionRequestRequestType {
    PUSH_RULESET_BYPASS("push_ruleset_bypass"),
    SECRET_SCANNING("secret_scanning"),
    SECRET_SCANNING_CLOSURE("secret_scanning_closure"),
    CODE_SCANNING_ALERT_DISMISSAL("code_scanning_alert_dismissal"),
    DEPENDABOT_ALERT_DISMISSAL("dependabot_alert_dismissal"),
    LICENSE_COMPLIANCE_DISMISSAL("license_compliance_dismissal"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookExemptionRequestRequestType> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookExemptionRequestRequestType.class, GitHubWebhookExemptionRequestRequestType::value);

    private final String value;

    GitHubWebhookExemptionRequestRequestType(final String value) {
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
    public static GitHubWebhookExemptionRequestRequestType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
