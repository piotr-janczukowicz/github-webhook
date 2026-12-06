package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookProjectsV2ItemContentType {
    ISSUE("Issue"),
    PULL_REQUEST("PullRequest"),
    DRAFT_ISSUE("DraftIssue"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookProjectsV2ItemContentType> VALUE_INDEX = EnumUtils.index(
            GitHubWebhookProjectsV2ItemContentType.class, GitHubWebhookProjectsV2ItemContentType::value);

    private final String value;

    GitHubWebhookProjectsV2ItemContentType(final String value) {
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
    public static GitHubWebhookProjectsV2ItemContentType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
