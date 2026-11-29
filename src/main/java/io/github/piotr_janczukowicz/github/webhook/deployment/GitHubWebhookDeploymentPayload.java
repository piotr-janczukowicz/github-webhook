package io.github.piotr_janczukowicz.github.webhook.deployment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        string = GitHubWebhookDeploymentPayload.Text.class,
        object = GitHubWebhookDeploymentPayload.Fields.class,
        unknown = GitHubWebhookDeploymentPayloadUnknown.class)
public sealed interface GitHubWebhookDeploymentPayload
        permits GitHubWebhookDeploymentPayload.Fields,
                GitHubWebhookDeploymentPayload.Text,
                GitHubWebhookDeploymentPayloadUnknown {

    static GitHubWebhookDeploymentPayload of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    static GitHubWebhookDeploymentPayload of(final String value) {
        return new Text(value);
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitHubWebhookDeploymentPayload {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }

    record Text(@JsonValue String value) implements GitHubWebhookDeploymentPayload {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
