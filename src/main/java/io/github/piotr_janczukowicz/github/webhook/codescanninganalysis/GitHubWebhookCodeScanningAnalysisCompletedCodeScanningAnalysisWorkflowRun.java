package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public record GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun(
        long id,
        int runAttempt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long workflowId) {}
