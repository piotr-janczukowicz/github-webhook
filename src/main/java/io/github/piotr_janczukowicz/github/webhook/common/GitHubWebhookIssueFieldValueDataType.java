package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookIssueFieldValueDataType {
    TEXT("text"),
    SINGLE_SELECT("single_select"),
    MULTI_SELECT("multi_select"),
    NUMBER("number"),
    DATE("date"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookIssueFieldValueDataType> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookIssueFieldValueDataType.class, GitHubWebhookIssueFieldValueDataType::value);

    private final String value;

    GitHubWebhookIssueFieldValueDataType(final String value) {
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
    public static GitHubWebhookIssueFieldValueDataType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
