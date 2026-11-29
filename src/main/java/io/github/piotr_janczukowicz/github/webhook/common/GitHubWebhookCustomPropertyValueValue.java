package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitHubWebhookCustomPropertyValueValue.Text.class,
        array = GitHubWebhookCustomPropertyValueValue.Texts.class,
        unknown = GitHubWebhookCustomPropertyValueValueUnknown.class)
public sealed interface GitHubWebhookCustomPropertyValueValue
        permits GitHubWebhookCustomPropertyValueValue.Text,
                GitHubWebhookCustomPropertyValueValue.Texts,
                GitHubWebhookCustomPropertyValueValueUnknown {

    static GitHubWebhookCustomPropertyValueValue of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookCustomPropertyValueValue of(final List<String> values) {
        return new Texts(values);
    }

    List<String> values();

    record Text(@JsonValue String value) implements GitHubWebhookCustomPropertyValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }

        @Override
        public List<String> values() {
            return List.of(value);
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubWebhookCustomPropertyValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
