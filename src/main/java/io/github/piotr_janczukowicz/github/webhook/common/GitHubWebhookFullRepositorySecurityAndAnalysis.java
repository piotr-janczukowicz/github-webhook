package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookFullRepositorySecurityAndAnalysis(
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity advancedSecurity,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity codeSecurity,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity dependabotSecurityUpdates,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanning,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningPushProtection,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningNonProviderPatterns,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningAiDetection,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningDelegatedAlertDismissal,
        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningDelegatedBypass,

        @Nullable GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions,

        @Nullable GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity secretScanningValidityChecks) {}
