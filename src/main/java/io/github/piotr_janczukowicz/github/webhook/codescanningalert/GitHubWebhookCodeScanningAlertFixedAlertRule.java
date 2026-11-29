package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeScanningAlertFixedAlertRule(
        String description,
        @Nullable String fullDescription,
        @Nullable String help,
        @Nullable String helpUri,
        String id,
        @Nullable String name,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity severity,

        @Nullable List<String> tags) {
    public GitHubWebhookCodeScanningAlertFixedAlertRule {
        requireNonNull(description, "description");
        requireNonNull(id, "id");
    }
}
