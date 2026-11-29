package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        string = GitHubWebhookPackagePublishedPackagePackageVersionBody.Text.class,
        object = GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields.class,
        unknown = GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown.class)
public sealed interface GitHubWebhookPackagePublishedPackagePackageVersionBody
        permits GitHubWebhookPackagePublishedPackagePackageVersionBody.Text,
                GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields,
                GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown {

    static GitHubWebhookPackagePublishedPackagePackageVersionBody of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionBody of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    record Text(@JsonValue String value) implements GitHubWebhookPackagePublishedPackagePackageVersionBody {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Fields(@JsonValue Map<String, Object> fields)
            implements GitHubWebhookPackagePublishedPackagePackageVersionBody {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }
}
