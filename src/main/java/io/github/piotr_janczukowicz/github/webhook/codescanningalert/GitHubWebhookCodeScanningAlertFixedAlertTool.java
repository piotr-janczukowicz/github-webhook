package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeScanningAlertFixedAlertTool(
        @Nullable String guid,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String version) {
    public GitHubWebhookCodeScanningAlertFixedAlertTool {
        requireNonNull(name, "name");
    }
}
