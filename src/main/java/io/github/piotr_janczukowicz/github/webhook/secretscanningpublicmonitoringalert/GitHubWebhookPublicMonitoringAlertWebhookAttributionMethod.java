package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.GHEC})
public enum GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod {
    MEMBER_ACTIVITY("member_activity"),
    VERIFIED_DOMAIN("verified_domain"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod.class,
                    GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod::value);

    private final String value;

    GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod(final String value) {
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
    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
