package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public record GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool(String name) {
    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool {
        requireNonNull(name, "name");
    }
}
