package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsUnknown(
        @JsonAnyGetter Map<String, Object> properties)
        implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsUnknown {
        requireNonNull(properties, "properties");
        properties = MapUtils.copyWithNullValues(properties);
    }
}
