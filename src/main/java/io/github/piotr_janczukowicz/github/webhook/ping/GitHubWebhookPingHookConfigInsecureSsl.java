package io.github.piotr_janczukowicz.github.webhook.ping;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@ValueUnion(
        string = GitHubWebhookPingHookConfigInsecureSsl.Text.class,
        number = GitHubWebhookPingHookConfigInsecureSsl.DecimalValue.class,
        unknown = GitHubWebhookPingHookConfigInsecureSslUnknown.class)
public sealed interface GitHubWebhookPingHookConfigInsecureSsl
        permits GitHubWebhookPingHookConfigInsecureSsl.Text,
                GitHubWebhookPingHookConfigInsecureSsl.DecimalValue,
                GitHubWebhookPingHookConfigInsecureSslUnknown {

    static GitHubWebhookPingHookConfigInsecureSsl of(final GitHubWebhookPingHookConfigInsecureSslText value) {
        return new Text(value);
    }

    static GitHubWebhookPingHookConfigInsecureSsl of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    record Text(@JsonValue GitHubWebhookPingHookConfigInsecureSslText value)
            implements GitHubWebhookPingHookConfigInsecureSsl {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubWebhookPingHookConfigInsecureSsl {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }
}
