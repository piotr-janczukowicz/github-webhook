package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.Text.class,
        integer = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.IntegerValue.class,
        unknown = GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown.class)
public sealed interface GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId
        permits GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.IntegerValue,
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId.Text,
                GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataIdUnknown {

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId of(final long value) {
        return new IntegerValue(value);
    }

    static GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value)
            implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitHubWebhookPackagePublishedPackagePackageVersionNugetMetadataId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
