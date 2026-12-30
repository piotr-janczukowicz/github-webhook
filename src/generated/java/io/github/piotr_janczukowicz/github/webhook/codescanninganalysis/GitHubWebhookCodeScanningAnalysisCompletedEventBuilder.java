package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAnalysisCompletedEventBuilder {

    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis codeScanningAnalysis;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAnalysisCompletedEventBuilder() {}

    public static GitHubWebhookCodeScanningAnalysisCompletedEventBuilder builder() {
        return new GitHubWebhookCodeScanningAnalysisCompletedEventBuilder();
    }

    public static GitHubWebhookCodeScanningAnalysisCompletedEventBuilder builder(final GitHubWebhookCodeScanningAnalysisCompletedEvent from) {
        return new GitHubWebhookCodeScanningAnalysisCompletedEventBuilder()
                .codeScanningAnalysis(from.codeScanningAnalysis())
                .repository(from.repository())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEventBuilder codeScanningAnalysis(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis codeScanningAnalysis) {
        this.codeScanningAnalysis = codeScanningAnalysis;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedEvent build() {
        return new GitHubWebhookCodeScanningAnalysisCompletedEvent(codeScanningAnalysis, repository, enterprise, installation, organization, sender);
    }
}
