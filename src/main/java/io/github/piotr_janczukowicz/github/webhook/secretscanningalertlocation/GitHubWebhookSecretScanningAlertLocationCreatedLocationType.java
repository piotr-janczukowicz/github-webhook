package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookSecretScanningAlertLocationCreatedLocationType {
    COMMIT("commit"),
    WIKI_COMMIT("wiki_commit"),
    ISSUE_TITLE("issue_title"),
    ISSUE_BODY("issue_body"),
    ISSUE_COMMENT("issue_comment"),
    DISCUSSION_TITLE("discussion_title"),
    DISCUSSION_BODY("discussion_body"),
    DISCUSSION_COMMENT("discussion_comment"),
    PULL_REQUEST_TITLE("pull_request_title"),
    PULL_REQUEST_BODY("pull_request_body"),
    PULL_REQUEST_COMMENT("pull_request_comment"),
    PULL_REQUEST_REVIEW("pull_request_review"),
    PULL_REQUEST_REVIEW_COMMENT("pull_request_review_comment"),
    ACTIONS_LOG("actions_log"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookSecretScanningAlertLocationCreatedLocationType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookSecretScanningAlertLocationCreatedLocationType.class,
                    GitHubWebhookSecretScanningAlertLocationCreatedLocationType::value);

    private final String value;

    GitHubWebhookSecretScanningAlertLocationCreatedLocationType(final String value) {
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
    public static GitHubWebhookSecretScanningAlertLocationCreatedLocationType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
