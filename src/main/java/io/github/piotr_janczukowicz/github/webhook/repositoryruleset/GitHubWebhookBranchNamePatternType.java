package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubWebhookBranchNamePatternType {
    BRANCH_NAME_PATTERN("branch_name_pattern"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookBranchNamePatternType> VALUE_INDEX =
            EnumUtils.index(GitHubWebhookBranchNamePatternType.class, GitHubWebhookBranchNamePatternType::value);

    private final String value;

    GitHubWebhookBranchNamePatternType(final String value) {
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
    public static GitHubWebhookBranchNamePatternType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
