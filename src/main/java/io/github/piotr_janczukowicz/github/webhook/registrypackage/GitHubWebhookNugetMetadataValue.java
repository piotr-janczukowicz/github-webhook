package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitHubWebhookNugetMetadataValue.Text.class,
        integer = GitHubWebhookNugetMetadataValue.IntegerValue.class,
        flag = GitHubWebhookNugetMetadataValue.Flag.class,
        object = GitHubWebhookNugetMetadataValueDetails.class,
        unknown = GitHubWebhookNugetMetadataValueUnknown.class)
public sealed interface GitHubWebhookNugetMetadataValue
        permits GitHubWebhookNugetMetadataValue.Flag,
                GitHubWebhookNugetMetadataValue.Text,
                GitHubWebhookNugetMetadataValue.IntegerValue,
                GitHubWebhookNugetMetadataValueDetails,
                GitHubWebhookNugetMetadataValueUnknown {

    static GitHubWebhookNugetMetadataValue of(final boolean value) {
        return new Flag(value);
    }

    static GitHubWebhookNugetMetadataValue of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookNugetMetadataValue of(final long value) {
        return new IntegerValue(value);
    }

    record Flag(@JsonValue boolean value) implements GitHubWebhookNugetMetadataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitHubWebhookNugetMetadataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubWebhookNugetMetadataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
