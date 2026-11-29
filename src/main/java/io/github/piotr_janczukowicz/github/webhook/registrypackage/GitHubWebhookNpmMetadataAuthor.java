package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        string = GitHubWebhookNpmMetadataAuthor.Text.class,
        object = GitHubWebhookNpmMetadataAuthor.Fields.class,
        unknown = GitHubWebhookNpmMetadataAuthorUnknown.class)
public sealed interface GitHubWebhookNpmMetadataAuthor
        permits GitHubWebhookNpmMetadataAuthor.Text,
                GitHubWebhookNpmMetadataAuthor.Fields,
                GitHubWebhookNpmMetadataAuthorUnknown {

    static GitHubWebhookNpmMetadataAuthor of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookNpmMetadataAuthor of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    record Text(@JsonValue String value) implements GitHubWebhookNpmMetadataAuthor {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitHubWebhookNpmMetadataAuthor {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }
}
