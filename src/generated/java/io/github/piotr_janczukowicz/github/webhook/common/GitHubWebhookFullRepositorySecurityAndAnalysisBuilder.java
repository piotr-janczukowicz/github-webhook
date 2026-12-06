package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookFullRepositorySecurityAndAnalysisBuilder {

    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity advancedSecurity;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity codeSecurity;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity dependabotSecurityUpdates;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanning;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningPushProtection;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningNonProviderPatterns;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningAiDetection;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningDelegatedAlertDismissal;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningDelegatedBypass;
    private GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions;
    private GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningValidityChecks;

    private GitHubWebhookFullRepositorySecurityAndAnalysisBuilder() {}

    public static GitHubWebhookFullRepositorySecurityAndAnalysisBuilder builder() {
        return new GitHubWebhookFullRepositorySecurityAndAnalysisBuilder();
    }

    public static GitHubWebhookFullRepositorySecurityAndAnalysisBuilder builder(final GitHubWebhookFullRepositorySecurityAndAnalysis from) {
        return new GitHubWebhookFullRepositorySecurityAndAnalysisBuilder()
                .advancedSecurity(from.advancedSecurity())
                .codeSecurity(from.codeSecurity())
                .dependabotSecurityUpdates(from.dependabotSecurityUpdates())
                .secretScanning(from.secretScanning())
                .secretScanningPushProtection(from.secretScanningPushProtection())
                .secretScanningNonProviderPatterns(from.secretScanningNonProviderPatterns())
                .secretScanningAiDetection(from.secretScanningAiDetection())
                .secretScanningDelegatedAlertDismissal(from.secretScanningDelegatedAlertDismissal())
                .secretScanningDelegatedBypass(from.secretScanningDelegatedBypass())
                .secretScanningDelegatedBypassOptions(from.secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(from.secretScanningValidityChecks());
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder advancedSecurity(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder codeSecurity(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder dependabotSecurityUpdates(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanning(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningPushProtection(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningNonProviderPatterns(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningAiDetection(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningAiDetection) {
        this.secretScanningAiDetection = secretScanningAiDetection;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningDelegatedAlertDismissal(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningDelegatedBypass(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningDelegatedBypass) {
        this.secretScanningDelegatedBypass = secretScanningDelegatedBypass;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningDelegatedBypassOptions(final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions) {
        this.secretScanningDelegatedBypassOptions = secretScanningDelegatedBypassOptions;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysisBuilder secretScanningValidityChecks(final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubWebhookFullRepositorySecurityAndAnalysis build() {
        return new GitHubWebhookFullRepositorySecurityAndAnalysis(advancedSecurity, codeSecurity, dependabotSecurityUpdates, secretScanning, secretScanningPushProtection, secretScanningNonProviderPatterns, secretScanningAiDetection, secretScanningDelegatedAlertDismissal, secretScanningDelegatedBypass, secretScanningDelegatedBypassOptions, secretScanningValidityChecks);
    }
}
