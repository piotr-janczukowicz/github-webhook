package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookRepositoryRulesetBypassActorActorType {
    INTEGRATION("Integration"),
    ORGANIZATIONADMIN("OrganizationAdmin"),
    REPOSITORYROLE("RepositoryRole"),
    TEAM("Team"),
    DEPLOYKEY("DeployKey"),
    USER("User"),
    ENTERPRISEOWNER("EnterpriseOwner"),
    ENTERPRISEROLE("EnterpriseRole"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookRepositoryRulesetBypassActorActorType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookRepositoryRulesetBypassActorActorType.class,
                    GitHubWebhookRepositoryRulesetBypassActorActorType::value);

    private final String value;

    GitHubWebhookRepositoryRulesetBypassActorActorType(final String value) {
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
    public static GitHubWebhookRepositoryRulesetBypassActorActorType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
