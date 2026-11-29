package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookMaxFilePathLengthType {
    MAX_FILE_PATH_LENGTH("max_file_path_length"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookMaxFilePathLengthType> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookMaxFilePathLengthType.class, GitHubWebhookMaxFilePathLengthType::value);

    private final String value;

    GitHubWebhookMaxFilePathLengthType(final String value) {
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
    public static GitHubWebhookMaxFilePathLengthType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
