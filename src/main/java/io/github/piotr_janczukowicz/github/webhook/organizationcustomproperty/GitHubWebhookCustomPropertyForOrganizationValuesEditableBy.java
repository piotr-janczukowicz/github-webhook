package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
public enum GitHubWebhookCustomPropertyForOrganizationValuesEditableBy {
    ENTERPRISE_ACTORS("enterprise_actors"),
    ENTERPRISE_AND_ORG_ACTORS("enterprise_and_org_actors"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookCustomPropertyForOrganizationValuesEditableBy> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookCustomPropertyForOrganizationValuesEditableBy.class,
                    GitHubWebhookCustomPropertyForOrganizationValuesEditableBy::value);

    private final String value;

    GitHubWebhookCustomPropertyForOrganizationValuesEditableBy(final String value) {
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
    public static GitHubWebhookCustomPropertyForOrganizationValuesEditableBy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
