package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDependabotAlertFixedAlertReachability(
        GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict verdict,
        @Nullable GitHubWebhookDependabotAlertFixedAlertReachabilityReason reason) {
    public GitHubWebhookDependabotAlertFixedAlertReachability {
        requireNonNull(verdict, "verdict");
    }
}
