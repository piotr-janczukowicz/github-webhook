package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public enum GitHubWebhookPullRequestDequeuedReason {
    UNKNOWN_REMOVAL_REASON("UNKNOWN_REMOVAL_REASON"),
    MANUAL("MANUAL"),
    MERGE("MERGE"),
    MERGE_CONFLICT("MERGE_CONFLICT"),
    CI_FAILURE("CI_FAILURE"),
    CI_TIMEOUT("CI_TIMEOUT"),
    ALREADY_MERGED("ALREADY_MERGED"),
    QUEUE_CLEARED("QUEUE_CLEARED"),
    ROLL_BACK("ROLL_BACK"),
    BRANCH_PROTECTIONS("BRANCH_PROTECTIONS"),
    GIT_TREE_INVALID("GIT_TREE_INVALID"),
    INVALID_MERGE_COMMIT("INVALID_MERGE_COMMIT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookPullRequestDequeuedReason> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookPullRequestDequeuedReason.class, GitHubWebhookPullRequestDequeuedReason::value);

    private final String value;

    GitHubWebhookPullRequestDequeuedReason(final String value) {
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
    public static GitHubWebhookPullRequestDequeuedReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
