package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.List;
import java.util.Map;

public record GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(
        @JsonValue Object value) implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown {
        requireNonNull(value, "value");
    }

    /**
     * Describes the value by the keys of a map or the type of any other value, never by its content, so that logging it
     * does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        final String shown = value instanceof Map<?, ?> map
                ? "keys=" + map.keySet()
                : "type="
                        + (value instanceof List<?> ? "List" : value.getClass().getSimpleName());
        return "GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown[" + shown + "]";
    }
}
