package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookFilePathRestrictionType {
    FILE_PATH_RESTRICTION("file_path_restriction"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookFilePathRestrictionType> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookFilePathRestrictionType.class, GitHubWebhookFilePathRestrictionType::value);

    private final String value;

    GitHubWebhookFilePathRestrictionType(final String value) {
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
    public static GitHubWebhookFilePathRestrictionType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
