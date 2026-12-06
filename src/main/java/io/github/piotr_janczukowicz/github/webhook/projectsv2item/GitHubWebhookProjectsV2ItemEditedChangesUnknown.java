package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookProjectsV2ItemEditedChangesUnknown(
        @JsonAnyGetter Map<String, Object> properties) implements GitHubWebhookProjectsV2ItemEditedChanges {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookProjectsV2ItemEditedChangesUnknown {
        requireNonNull(properties, "properties");
    }

    /**
     * Describes the branch by the keys of its properties, with no value, so that logging it does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubWebhookProjectsV2ItemEditedChangesUnknown[propertyKeys=" + properties.keySet() + "]";
    }
}
