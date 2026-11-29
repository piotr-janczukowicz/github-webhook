package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitHubWebhookCustomPropertyForOrganizationDefaultValue.Text.class,
        array = GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts.class,
        unknown = GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown.class)
public sealed interface GitHubWebhookCustomPropertyForOrganizationDefaultValue
        permits GitHubWebhookCustomPropertyForOrganizationDefaultValue.Text,
                GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts,
                GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown {

    static GitHubWebhookCustomPropertyForOrganizationDefaultValue of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookCustomPropertyForOrganizationDefaultValue of(final List<String> values) {
        return new Texts(values);
    }

    List<String> values();

    record Text(@JsonValue String value) implements GitHubWebhookCustomPropertyForOrganizationDefaultValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }

        @Override
        public List<String> values() {
            return List.of(value);
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubWebhookCustomPropertyForOrganizationDefaultValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
