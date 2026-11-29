package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
@RecordBuilder
public record GitHubWebhookSecretScanningAlertDismissalRequestDataItem(
        @Nullable GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason reason,
        @Nullable String secretType,
        @Nullable String alertNumber) {}
