package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@ValueUnion(
        string = GitHubWebhookIssueFieldValueValue.Text.class,
        integer = GitHubWebhookIssueFieldValueValue.IntegerValue.class,
        number = GitHubWebhookIssueFieldValueValue.DecimalValue.class,
        unknown = GitHubWebhookIssueFieldValueValueUnknown.class)
public sealed interface GitHubWebhookIssueFieldValueValue
        permits GitHubWebhookIssueFieldValueValue.Text,
                GitHubWebhookIssueFieldValueValue.DecimalValue,
                GitHubWebhookIssueFieldValueValue.IntegerValue,
                GitHubWebhookIssueFieldValueValueUnknown {

    static GitHubWebhookIssueFieldValueValue of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookIssueFieldValueValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitHubWebhookIssueFieldValueValue of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubWebhookIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubWebhookIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubWebhookIssueFieldValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
