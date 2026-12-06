package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecretScanningAlertCreatedAlertMetadata(String key, String value) {
    public GitHubWebhookSecretScanningAlertCreatedAlertMetadata {
        requireNonNull(key, "key");
        requireNonNull(value, "value");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitHubWebhookSecretScanningAlertCreatedAlertMetadata[key=" + key + ", value=<redacted>]";
    }
}
