package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssueLabel(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String url,
        @Nullable String name,
        @Nullable String description,
        @Nullable String color,
        @JsonProperty("default") @Nullable Boolean defaultValue,
        @Nullable GitHubWebhookSimpleUser archivedBy) {
    /**
     * Reads a bare string, which is sent in place of the object, as the object with only its name.
     *
     * @param text the name
     * @return the object
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GitHubWebhookIssueLabel ofText(final String text) {
        requireNonNull(text, "text");
        return GitHubWebhookIssueLabelBuilder.builder().name(text).build();
    }
}
