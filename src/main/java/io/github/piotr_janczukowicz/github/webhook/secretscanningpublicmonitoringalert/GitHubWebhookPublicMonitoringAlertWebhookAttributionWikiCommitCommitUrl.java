package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl(
        String path,

        int startLine,

        int endLine,

        int startColumn,

        int endColumn,

        String blobSha,
        String pageUrl,
        String commitSha,
        String commitUrl)
        implements GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommit {
    public GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl {
        requireNonNull(path, "path");
        requireNonNull(blobSha, "blobSha");
        requireNonNull(pageUrl, "pageUrl");
        requireNonNull(commitSha, "commitSha");
        requireNonNull(commitUrl, "commitUrl");
    }
}
