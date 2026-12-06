package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookCodeScanningAlertReopenedByUserAlertTool(
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String version) {
    public GitHubWebhookCodeScanningAlertReopenedByUserAlertTool {
        requireNonNull(name, "name");
    }
}
