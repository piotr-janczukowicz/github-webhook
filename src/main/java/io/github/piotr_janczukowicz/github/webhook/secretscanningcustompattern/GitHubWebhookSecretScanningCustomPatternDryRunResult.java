package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public record GitHubWebhookSecretScanningCustomPatternDryRunResult(
        long id,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String customPatternVersion,
        GitHubWebhookSecretScanningCustomPatternDryRunResultStatus status,
        int matchCount,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String reason) {
    public GitHubWebhookSecretScanningCustomPatternDryRunResult {
        requireNonNull(name, "name");
        requireNonNull(status, "status");
    }
}
