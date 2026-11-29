package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.Text.class,
        integer = GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.IntegerValue.class,
        object = GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails.class,
        unknown = GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknown.class)
public sealed interface GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo
        permits GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.Text,
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.IntegerValue,
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails,
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknown {

    static GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
