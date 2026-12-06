package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookActorType {
    USER("User"),
    TEAM("Team"),
    INTEGRATION_INSTALLATION("IntegrationInstallation"),
    REPOSITORY_ROLE("RepositoryRole"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookActorType> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookActorType.class, GitHubWebhookActorType::value);

    private final String value;

    GitHubWebhookActorType(final String value) {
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
    public static GitHubWebhookActorType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
