package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookMergeGroup(
        String headSha, String headRef, String baseSha, String baseRef, GitHubWebhookSimpleCommit headCommit) {
    public GitHubWebhookMergeGroup {
        requireNonNull(headSha, "headSha");
        requireNonNull(headRef, "headRef");
        requireNonNull(baseSha, "baseSha");
        requireNonNull(baseRef, "baseRef");
        requireNonNull(headCommit, "headCommit");
    }
}
