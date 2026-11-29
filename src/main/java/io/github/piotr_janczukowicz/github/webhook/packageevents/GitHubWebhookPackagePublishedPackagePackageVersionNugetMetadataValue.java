package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Text.class,
        integer = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.IntegerValue.class,
        flag = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Flag.class,
        object = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails.class,
        unknown = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown.class)
public sealed interface GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue
        permits GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Flag,
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.Text,
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue.IntegerValue,
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueDetails,
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValueUnknown {

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue of(final boolean value) {
        return new Flag(value);
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue of(final long value) {
        return new IntegerValue(value);
    }

    record Flag(@JsonValue boolean value)
            implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value)
            implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value)
            implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
