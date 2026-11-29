package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPublicMonitoringAlertWebhookValidity;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPublicMonitoringAlertWebhook(
        int number,
        String url,
        String secretType,
        String secretTypeDisplayName,
        Instant createdAt,
        GitHubWebhookPublicMonitoringAlertWebhookValidity validity,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookPublicMonitoringAlertWebhookRepository repository,

        @Nullable GitHubWebhookBaseGist gist,
        GitHubWebhookPublicMonitoringAlertWebhookAttribution attribution) {
    public GitHubWebhookPublicMonitoringAlertWebhook {
        requireNonNull(url, "url");
        requireNonNull(secretType, "secretType");
        requireNonNull(secretTypeDisplayName, "secretTypeDisplayName");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(validity, "validity");
        requireNonNull(attribution, "attribution");
    }
}
