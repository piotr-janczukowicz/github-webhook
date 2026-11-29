package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        string = GitHubWebhookNpmMetadataDist.Text.class,
        object = GitHubWebhookNpmMetadataDist.Fields.class,
        unknown = GitHubWebhookNpmMetadataDistUnknown.class)
public sealed interface GitHubWebhookNpmMetadataDist
        permits GitHubWebhookNpmMetadataDist.Text,
                GitHubWebhookNpmMetadataDist.Fields,
                GitHubWebhookNpmMetadataDistUnknown {

    static GitHubWebhookNpmMetadataDist of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookNpmMetadataDist of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    record Text(@JsonValue String value) implements GitHubWebhookNpmMetadataDist {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitHubWebhookNpmMetadataDist {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }
}
