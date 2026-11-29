package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public enum GitHubWebhookDependabotAlertWithdrawnAlertState {
    WITHDRAWN("withdrawn"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookDependabotAlertWithdrawnAlertState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookDependabotAlertWithdrawnAlertState.class,
                    GitHubWebhookDependabotAlertWithdrawnAlertState::value);

    private final String value;

    GitHubWebhookDependabotAlertWithdrawnAlertState(final String value) {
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
    public static GitHubWebhookDependabotAlertWithdrawnAlertState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
