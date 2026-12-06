package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningParametersBuilder {

    private List<GitHubWebhookCodeScanningTool> codeScanningTools;

    private GitHubWebhookCodeScanningParametersBuilder() {}

    public static GitHubWebhookCodeScanningParametersBuilder builder() {
        return new GitHubWebhookCodeScanningParametersBuilder();
    }

    public static GitHubWebhookCodeScanningParametersBuilder builder(final GitHubWebhookCodeScanningParameters from) {
        return new GitHubWebhookCodeScanningParametersBuilder()
                .codeScanningTools(from.codeScanningTools());
    }

    public GitHubWebhookCodeScanningParametersBuilder codeScanningTools(final List<GitHubWebhookCodeScanningTool> codeScanningTools) {
        this.codeScanningTools = codeScanningTools;
        return this;
    }

    public GitHubWebhookCodeScanningParameters build() {
        return new GitHubWebhookCodeScanningParameters(codeScanningTools);
    }
}
