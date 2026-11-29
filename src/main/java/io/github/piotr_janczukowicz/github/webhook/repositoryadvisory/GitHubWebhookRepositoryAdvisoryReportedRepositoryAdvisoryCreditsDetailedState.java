package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public enum GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState {
    ACCEPTED("accepted"),
    DECLINED("declined"),
    PENDING("pending"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<
                    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState.class,
                    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState::value);

    private final String value;

    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState(final String value) {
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
    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
