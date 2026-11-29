package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitHubWebhookOrganizationCustomPropertyDefaultValue.Text.class,
        array = GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts.class,
        unknown = GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown.class)
public sealed interface GitHubWebhookOrganizationCustomPropertyDefaultValue
        permits GitHubWebhookOrganizationCustomPropertyDefaultValue.Text,
                GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts,
                GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown {

    static GitHubWebhookOrganizationCustomPropertyDefaultValue of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookOrganizationCustomPropertyDefaultValue of(final List<String> values) {
        return new Texts(values);
    }

    List<String> values();

    record Text(@JsonValue String value) implements GitHubWebhookOrganizationCustomPropertyDefaultValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }

        @Override
        public List<String> values() {
            return List.of(value);
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubWebhookOrganizationCustomPropertyDefaultValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
