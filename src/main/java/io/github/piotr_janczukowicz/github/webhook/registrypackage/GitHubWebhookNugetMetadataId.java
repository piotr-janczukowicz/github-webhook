package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        string = GitHubWebhookNugetMetadataId.Text.class,
        integer = GitHubWebhookNugetMetadataId.IntegerValue.class,
        object = GitHubWebhookNugetMetadataId.Fields.class,
        unknown = GitHubWebhookNugetMetadataIdUnknown.class)
public sealed interface GitHubWebhookNugetMetadataId
        permits GitHubWebhookNugetMetadataId.Text,
                GitHubWebhookNugetMetadataId.Fields,
                GitHubWebhookNugetMetadataId.IntegerValue,
                GitHubWebhookNugetMetadataIdUnknown {

    static GitHubWebhookNugetMetadataId of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookNugetMetadataId of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    static GitHubWebhookNugetMetadataId of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubWebhookNugetMetadataId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitHubWebhookNugetMetadataId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubWebhookNugetMetadataId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
