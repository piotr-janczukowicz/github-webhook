package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import java.time.Instant;
import java.util.List;

final class RepositoryRulesetCatalogFixtures {

    private RepositoryRulesetCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookActor webhookActor() {
        return GitHubWebhookActorBuilder.builder()
                .id(3_000_000_000L)
                .type(GitHubWebhookActorType.USER)
                .build();
    }

    static GitHubWebhookBranchNamePattern webhookBranchNamePattern() {
        return GitHubWebhookBranchNamePatternBuilder.builder()
                .type(GitHubWebhookBranchNamePatternType.BRANCH_NAME_PATTERN)
                .parameters(webhookTagNamePatternParameters())
                .build();
    }

    static GitHubWebhookCodeCoverage webhookCodeCoverage() {
        return GitHubWebhookCodeCoverageBuilder.builder()
                .type(GitHubWebhookCodeCoverageType.CODE_COVERAGE)
                .parameters(webhookCodeCoverageParameters())
                .build();
    }

    static GitHubWebhookCodeCoverageParameters webhookCodeCoverageParameters() {
        return GitHubWebhookCodeCoverageParametersBuilder.builder()
                .maxCoverageDrop(1.5)
                .minimumCoverage(1.5)
                .build();
    }

    static GitHubWebhookCodeQuality webhookCodeQuality() {
        return GitHubWebhookCodeQualityBuilder.builder()
                .type(GitHubWebhookCodeQualityType.CODE_QUALITY)
                .parameters(webhookCodeQualityParameters())
                .build();
    }

    static GitHubWebhookCodeQualityParameters webhookCodeQualityParameters() {
        return GitHubWebhookCodeQualityParametersBuilder.builder()
                .severity(GitHubWebhookCodeQualityParametersSeverity.ERRORS)
                .build();
    }

    static GitHubWebhookCodeScanning webhookCodeScanning() {
        return GitHubWebhookCodeScanningBuilder.builder()
                .type(GitHubWebhookCodeScanningType.CODE_SCANNING)
                .parameters(webhookCodeScanningParameters())
                .build();
    }

    static GitHubWebhookCodeScanningParameters webhookCodeScanningParameters() {
        return GitHubWebhookCodeScanningParametersBuilder.builder()
                .codeScanningTools(List.of(webhookCodeScanningTool()))
                .build();
    }

    static GitHubWebhookCodeScanningTool webhookCodeScanningTool() {
        return GitHubWebhookCodeScanningToolBuilder.builder()
                .alertsThreshold(GitHubWebhookCodeScanningToolAlertsThreshold.NONE)
                .securityAlertsThreshold(GitHubWebhookCodeScanningToolSecurityAlertsThreshold.NONE)
                .tool("tool")
                .build();
    }

    static GitHubWebhookCommitAuthorEmailPattern webhookCommitAuthorEmailPattern() {
        return GitHubWebhookCommitAuthorEmailPatternBuilder.builder()
                .type(GitHubWebhookCommitAuthorEmailPatternType.COMMIT_AUTHOR_EMAIL_PATTERN)
                .parameters(webhookTagNamePatternParameters())
                .build();
    }

    static GitHubWebhookCommitMessagePattern webhookCommitMessagePattern() {
        return GitHubWebhookCommitMessagePatternBuilder.builder()
                .type(GitHubWebhookCommitMessagePatternType.COMMIT_MESSAGE_PATTERN)
                .parameters(webhookTagNamePatternParameters())
                .build();
    }

    static GitHubWebhookCommitterEmailPattern webhookCommitterEmailPattern() {
        return GitHubWebhookCommitterEmailPatternBuilder.builder()
                .type(GitHubWebhookCommitterEmailPatternType.COMMITTER_EMAIL_PATTERN)
                .parameters(webhookTagNamePatternParameters())
                .build();
    }

    static GitHubWebhookCopilotCodeReview webhookCopilotCodeReview() {
        return GitHubWebhookCopilotCodeReviewBuilder.builder()
                .type(GitHubWebhookCopilotCodeReviewType.COPILOT_CODE_REVIEW)
                .parameters(webhookCopilotCodeReviewParameters())
                .build();
    }

    static GitHubWebhookCopilotCodeReviewParameters webhookCopilotCodeReviewParameters() {
        return GitHubWebhookCopilotCodeReviewParametersBuilder.builder()
                .reviewDraftPullRequests(true)
                .reviewOnPush(true)
                .build();
    }

    static GitHubWebhookCreation webhookCreation() {
        return GitHubWebhookCreationBuilder.builder()
                .type(GitHubWebhookCreationType.CREATION)
                .build();
    }

    static GitHubWebhookDeletion webhookDeletion() {
        return GitHubWebhookDeletionBuilder.builder()
                .type(GitHubWebhookDeletionType.DELETION)
                .build();
    }

    static GitHubWebhookDismissalRestriction webhookDismissalRestriction() {
        return GitHubWebhookDismissalRestrictionBuilder.builder()
                .allowedActors(List.of(webhookActor()))
                .enabled(true)
                .build();
    }

    static GitHubWebhookFileExtensionRestriction webhookFileExtensionRestriction() {
        return GitHubWebhookFileExtensionRestrictionBuilder.builder()
                .type(GitHubWebhookFileExtensionRestrictionType.FILE_EXTENSION_RESTRICTION)
                .parameters(webhookFileExtensionRestrictionParameters())
                .build();
    }

    static GitHubWebhookFileExtensionRestrictionParameters webhookFileExtensionRestrictionParameters() {
        return GitHubWebhookFileExtensionRestrictionParametersBuilder.builder()
                .restrictedFileExtensions(List.of("restricted_file_extension"))
                .build();
    }

    static GitHubWebhookFilePathRestriction webhookFilePathRestriction() {
        return GitHubWebhookFilePathRestrictionBuilder.builder()
                .type(GitHubWebhookFilePathRestrictionType.FILE_PATH_RESTRICTION)
                .parameters(webhookFilePathRestrictionParameters())
                .build();
    }

    static GitHubWebhookFilePathRestrictionParameters webhookFilePathRestrictionParameters() {
        return GitHubWebhookFilePathRestrictionParametersBuilder.builder()
                .ignoredFilePaths(List.of("ignored_file_path"))
                .restrictedFilePaths(List.of("restricted_file_path"))
                .build();
    }

    static GitHubWebhookLicenseComplianceScanning webhookLicenseComplianceScanning() {
        return GitHubWebhookLicenseComplianceScanningBuilder.builder()
                .type(GitHubWebhookLicenseComplianceScanningType.LICENSE_COMPLIANCE_SCANNING)
                .build();
    }

    static GitHubWebhookMaxFilePathLength webhookMaxFilePathLength() {
        return GitHubWebhookMaxFilePathLengthBuilder.builder()
                .type(GitHubWebhookMaxFilePathLengthType.MAX_FILE_PATH_LENGTH)
                .parameters(webhookMaxFilePathLengthParameters())
                .build();
    }

    static GitHubWebhookMaxFilePathLengthParameters webhookMaxFilePathLengthParameters() {
        return GitHubWebhookMaxFilePathLengthParametersBuilder.builder()
                .maxFilePathLength(1)
                .build();
    }

    static GitHubWebhookMaxFileSize webhookMaxFileSize() {
        return GitHubWebhookMaxFileSizeBuilder.builder()
                .type(GitHubWebhookMaxFileSizeType.MAX_FILE_SIZE)
                .parameters(webhookMaxFileSizeParameters())
                .build();
    }

    static GitHubWebhookMaxFileSizeParameters webhookMaxFileSizeParameters() {
        return GitHubWebhookMaxFileSizeParametersBuilder.builder()
                .ignoredFilePaths(List.of("ignored_file_path"))
                .maxFileSize(100L)
                .build();
    }

    static GitHubWebhookMergeQueue webhookMergeQueue() {
        return GitHubWebhookMergeQueueBuilder.builder()
                .type(GitHubWebhookMergeQueueType.MERGE_QUEUE)
                .parameters(webhookMergeQueueParameters())
                .build();
    }

    static GitHubWebhookMergeQueueParameters webhookMergeQueueParameters() {
        return GitHubWebhookMergeQueueParametersBuilder.builder()
                .checkResponseTimeoutMinutes(1)
                .groupingStrategy(GitHubWebhookMergeQueueParametersGroupingStrategy.ALLGREEN)
                .maxEntriesToBuild(1)
                .maxEntriesToMerge(1)
                .mergeMethod(GitHubWebhookMergeQueueParametersMergeMethod.MERGE)
                .minEntriesToMerge(1)
                .minEntriesToMergeWaitMinutes(1)
                .build();
    }

    static GitHubWebhookNonFastForward webhookNonFastForward() {
        return GitHubWebhookNonFastForwardBuilder.builder()
                .type(GitHubWebhookNonFastForwardType.NON_FAST_FORWARD)
                .build();
    }

    static GitHubWebhookOrganizationRulesetConditions webhookOrganizationRulesetConditions() {
        return GitHubWebhookOrganizationRulesetConditionsBuilder.builder()
                .refName(webhookOrganizationRulesetConditionsRefName())
                .repositoryName(webhookOrganizationRulesetConditionsRepositoryName())
                .build();
    }

    static GitHubWebhookOrganizationRulesetConditionsRefName webhookOrganizationRulesetConditionsRefName() {
        return GitHubWebhookOrganizationRulesetConditionsRefNameBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .build();
    }

    static GitHubWebhookOrganizationRulesetConditionsRepositoryId webhookOrganizationRulesetConditionsRepositoryId() {
        return GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder.builder()
                .repositoryIds(List.of(3_000_000_000L))
                .build();
    }

    static GitHubWebhookOrganizationRulesetConditionsRepositoryName
            webhookOrganizationRulesetConditionsRepositoryName() {
        return GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .protectedValue(true)
                .build();
    }

    static GitHubWebhookOrganizationRulesetConditionsRepositoryProperty
            webhookOrganizationRulesetConditionsRepositoryProperty() {
        return GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder.builder()
                .include(List.of(webhookRepositoryRulesetPropertyTargetingDefinition()))
                .exclude(List.of(webhookRepositoryRulesetPropertyTargetingDefinition()))
                .build();
    }

    static GitHubWebhookPullRequest webhookPullRequest() {
        return GitHubWebhookPullRequestBuilder.builder()
                .type(GitHubWebhookPullRequestType.PULL_REQUEST)
                .parameters(webhookPullRequestParameters())
                .build();
    }

    static GitHubWebhookPullRequestParameters webhookPullRequestParameters() {
        return GitHubWebhookPullRequestParametersBuilder.builder()
                .allowedMergeMethods(List.of(GitHubWebhookPullRequestAutoMergeMergeMethod.MERGE))
                .dismissStaleReviewsOnPush(true)
                .dismissalRestriction(webhookDismissalRestriction())
                .requireCodeOwnerReview(true)
                .requireExtraApprovalForUnattributedChanges(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredReviewThreadResolution(true)
                .requiredReviewers(List.of(webhookRequiredReviewerConfiguration()))
                .build();
    }

    static GitHubWebhookRepositoryRuleset webhookRepositoryRuleset() {
        return GitHubWebhookRepositoryRulesetBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .target(GitHubWebhookRepositoryRulesetTarget.BRANCH)
                .sourceType(GitHubWebhookRepositoryRulesetSourceType.REPOSITORY)
                .source("source")
                .enforcement(GitHubWebhookRepositoryRulesetEnforcement.DISABLED)
                .bypassActors(List.of(webhookRepositoryRulesetBypassActor()))
                .currentUserCanBypass(GitHubWebhookRepositoryRulesetCurrentUserCanBypass.ALWAYS)
                .nodeId("node_id")
                .links(webhookRepositoryRulesetLinks())
                .conditions(webhookRepositoryRulesetConditionsForRefNames())
                .rules(List.of(webhookCreation()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookRepositoryRulesetBypassActor webhookRepositoryRulesetBypassActor() {
        return GitHubWebhookRepositoryRulesetBypassActorBuilder.builder()
                .actorId(3_000_000_000L)
                .actorType(GitHubWebhookRepositoryRulesetBypassActorActorType.INTEGRATION)
                .bypassMode(GitHubWebhookRepositoryRulesetBypassActorBypassMode.ALWAYS)
                .build();
    }

    static GitHubWebhookRepositoryRulesetConditionsForRefNames webhookRepositoryRulesetConditionsForRefNames() {
        return GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder.builder()
                .refName(webhookOrganizationRulesetConditionsRefName())
                .build();
    }

    static GitHubWebhookRepositoryRulesetCreatedEvent webhookRepositoryRulesetCreatedEvent() {
        return GitHubWebhookRepositoryRulesetCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositoryRuleset(webhookRepositoryRuleset())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryRulesetDeletedEvent webhookRepositoryRulesetDeletedEvent() {
        return GitHubWebhookRepositoryRulesetDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositoryRuleset(webhookRepositoryRuleset())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChanges webhookRepositoryRulesetEditedChanges() {
        return GitHubWebhookRepositoryRulesetEditedChangesBuilder.builder()
                .name(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .enforcement(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .conditions(webhookRepositoryRulesetEditedChangesConditions())
                .rules(webhookRepositoryRulesetEditedChangesRules())
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChangesConditions webhookRepositoryRulesetEditedChangesConditions() {
        return GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder.builder()
                .added(List.of(webhookRepositoryRulesetConditionsForRefNames()))
                .deleted(List.of(webhookRepositoryRulesetConditionsForRefNames()))
                .updated(List.of(webhookRepositoryRulesetEditedChangesConditionsUpdated()))
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated
            webhookRepositoryRulesetEditedChangesConditionsUpdated() {
        return GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder.builder()
                .condition(webhookRepositoryRulesetConditionsForRefNames())
                .changes(webhookRepositoryRulesetEditedChangesConditionsUpdatedChanges())
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges
            webhookRepositoryRulesetEditedChangesConditionsUpdatedChanges() {
        return GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder.builder()
                .conditionType(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .target(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .include(CommonCatalogFixtures.webhookRepositoryEditedChangesTopics())
                .exclude(CommonCatalogFixtures.webhookRepositoryEditedChangesTopics())
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChangesRules webhookRepositoryRulesetEditedChangesRules() {
        return GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder.builder()
                .added(List.of(webhookCreation()))
                .deleted(List.of(webhookCreation()))
                .updated(List.of(webhookRepositoryRulesetEditedChangesRulesUpdated()))
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated webhookRepositoryRulesetEditedChangesRulesUpdated() {
        return GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder.builder()
                .rule(webhookCreation())
                .changes(webhookRepositoryRulesetEditedChangesRulesUpdatedChanges())
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges
            webhookRepositoryRulesetEditedChangesRulesUpdatedChanges() {
        return GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder.builder()
                .configuration(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .ruleType(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .pattern(CommonCatalogFixtures.webhookProjectCardEditedChangesNote())
                .build();
    }

    static GitHubWebhookRepositoryRulesetEditedEvent webhookRepositoryRulesetEditedEvent() {
        return GitHubWebhookRepositoryRulesetEditedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .repositoryRuleset(webhookRepositoryRuleset())
                .changes(webhookRepositoryRulesetEditedChanges())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookRepositoryRulesetLinks webhookRepositoryRulesetLinks() {
        return GitHubWebhookRepositoryRulesetLinksBuilder.builder()
                .self(webhookRepositoryRulesetLinksHtml())
                .html(webhookRepositoryRulesetLinksHtml())
                .build();
    }

    static GitHubWebhookRepositoryRulesetLinksHtml webhookRepositoryRulesetLinksHtml() {
        return GitHubWebhookRepositoryRulesetLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static GitHubWebhookRepositoryRulesetPropertyTargetingDefinition
            webhookRepositoryRulesetPropertyTargetingDefinition() {
        return GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder.builder()
                .name("name")
                .propertyValues(List.of("property_value"))
                .source(GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource.CUSTOM)
                .build();
    }

    static GitHubWebhookRequiredDeployments webhookRequiredDeployments() {
        return GitHubWebhookRequiredDeploymentsBuilder.builder()
                .type(GitHubWebhookRequiredDeploymentsType.REQUIRED_DEPLOYMENTS)
                .parameters(webhookRequiredDeploymentsParameters())
                .build();
    }

    static GitHubWebhookRequiredDeploymentsParameters webhookRequiredDeploymentsParameters() {
        return GitHubWebhookRequiredDeploymentsParametersBuilder.builder()
                .requiredDeploymentEnvironments(List.of("required_deployment_environment"))
                .build();
    }

    static GitHubWebhookRequiredLinearHistory webhookRequiredLinearHistory() {
        return GitHubWebhookRequiredLinearHistoryBuilder.builder()
                .type(GitHubWebhookRequiredLinearHistoryType.REQUIRED_LINEAR_HISTORY)
                .build();
    }

    static GitHubWebhookRequiredReviewerConfiguration webhookRequiredReviewerConfiguration() {
        return GitHubWebhookRequiredReviewerConfigurationBuilder.builder()
                .filePatterns(List.of("file_pattern"))
                .minimumApprovals(1)
                .reviewer(webhookReviewer())
                .build();
    }

    static GitHubWebhookRequiredSignatures webhookRequiredSignatures() {
        return GitHubWebhookRequiredSignaturesBuilder.builder()
                .type(GitHubWebhookRequiredSignaturesType.REQUIRED_SIGNATURES)
                .build();
    }

    static GitHubWebhookRequiredStatusChecks webhookRequiredStatusChecks() {
        return GitHubWebhookRequiredStatusChecksBuilder.builder()
                .type(GitHubWebhookRequiredStatusChecksType.REQUIRED_STATUS_CHECKS)
                .parameters(webhookRequiredStatusChecksParameters())
                .build();
    }

    static GitHubWebhookRequiredStatusChecksParameters webhookRequiredStatusChecksParameters() {
        return GitHubWebhookRequiredStatusChecksParametersBuilder.builder()
                .doNotEnforceOnCreate(true)
                .requiredStatusChecks(List.of(webhookStatusCheckConfiguration()))
                .strictRequiredStatusChecksPolicy(true)
                .build();
    }

    static GitHubWebhookReviewer webhookReviewer() {
        return GitHubWebhookReviewerBuilder.builder()
                .id(3_000_000_000L)
                .type(GitHubWebhookReviewerType.TEAM)
                .build();
    }

    static GitHubWebhookStatusCheckConfiguration webhookStatusCheckConfiguration() {
        return GitHubWebhookStatusCheckConfigurationBuilder.builder()
                .context("context")
                .integrationId(3_000_000_000L)
                .build();
    }

    static GitHubWebhookTagNamePattern webhookTagNamePattern() {
        return GitHubWebhookTagNamePatternBuilder.builder()
                .type(GitHubWebhookTagNamePatternType.TAG_NAME_PATTERN)
                .parameters(webhookTagNamePatternParameters())
                .build();
    }

    static GitHubWebhookTagNamePatternParameters webhookTagNamePatternParameters() {
        return GitHubWebhookTagNamePatternParametersBuilder.builder()
                .name("name")
                .negate(true)
                .operator(GitHubWebhookTagNamePatternParametersOperator.STARTS_WITH)
                .pattern("pattern")
                .build();
    }

    static GitHubWebhookUpdate webhookUpdate() {
        return GitHubWebhookUpdateBuilder.builder()
                .type(GitHubWebhookUpdateType.UPDATE)
                .parameters(webhookUpdateParameters())
                .build();
    }

    static GitHubWebhookUpdateParameters webhookUpdateParameters() {
        return GitHubWebhookUpdateParametersBuilder.builder()
                .updateAllowsFetchAndMerge(true)
                .build();
    }

    static GitHubWebhookWorkflowFileReference webhookWorkflowFileReference() {
        return GitHubWebhookWorkflowFileReferenceBuilder.builder()
                .path("path")
                .ref("ref")
                .repositoryId(3_000_000_000L)
                .sha("sha")
                .build();
    }

    static GitHubWebhookWorkflows webhookWorkflows() {
        return GitHubWebhookWorkflowsBuilder.builder()
                .type(GitHubWebhookWorkflowsType.WORKFLOWS)
                .parameters(webhookWorkflowsParameters())
                .build();
    }

    static GitHubWebhookWorkflowsParameters webhookWorkflowsParameters() {
        return GitHubWebhookWorkflowsParametersBuilder.builder()
                .doNotEnforceOnCreate(true)
                .workflows(List.of(webhookWorkflowFileReference()))
                .build();
    }
}
