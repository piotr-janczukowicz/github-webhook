package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl(
        String path,

        int startLine,

        int endLine,

        int startColumn,

        int endColumn,

        String blobSha,
        String blobUrl,
        String commitSha,
        String commitUrl,
        @Nullable String htmlUrl)
        implements GitHubWebhookPublicMonitoringAlertWebhookAttributionCommit {
    public GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl {
        requireNonNull(path, "path");
        requireNonNull(blobSha, "blobSha");
        requireNonNull(blobUrl, "blobUrl");
        requireNonNull(commitSha, "commitSha");
        requireNonNull(commitUrl, "commitUrl");
    }
}
