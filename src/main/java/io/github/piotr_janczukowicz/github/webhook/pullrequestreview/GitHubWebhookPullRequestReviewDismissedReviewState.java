package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookPullRequestReviewDismissedReviewState {
    DISMISSED("dismissed"),
    APPROVED("approved"),
    CHANGES_REQUESTED("changes_requested"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookPullRequestReviewDismissedReviewState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookPullRequestReviewDismissedReviewState.class,
                    GitHubWebhookPullRequestReviewDismissedReviewState::value);

    private final String value;

    GitHubWebhookPullRequestReviewDismissedReviewState(final String value) {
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
    public static GitHubWebhookPullRequestReviewDismissedReviewState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
