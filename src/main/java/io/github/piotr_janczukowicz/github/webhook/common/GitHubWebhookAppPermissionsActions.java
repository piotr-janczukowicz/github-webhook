package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookAppPermissionsActions {
    READ("read"),
    WRITE("write"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookAppPermissionsActions> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookAppPermissionsActions.class, GitHubWebhookAppPermissionsActions::value);

    private final String value;

    GitHubWebhookAppPermissionsActions(final String value) {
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
    public static GitHubWebhookAppPermissionsActions of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
