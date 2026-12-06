package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecretScanningAlertLocationCreatedLocation(
        @Nullable GitHubWebhookSecretScanningAlertLocationCreatedLocationType type,
        @Nullable GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails details) {}
