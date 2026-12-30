package io.github.piotr_janczukowicz.github.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.branchprotectionrule.GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel;
import io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunStatus;
import io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent;
import io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookCheckSuiteRequestedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookAlertInstanceState;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertClosedByUserAlertState;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertCreatedAlertState;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertFixedAlertState;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason;
import io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertReopenedByUserAlertState;
import io.github.piotr_janczukowicz.github.webhook.codescanninganalysis.GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationCopilotRequests;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationProjects;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsProfile;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCodeScanningAlertDismissalRequestDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertDismissalRequestDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionStateReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestMetadataReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestRequestType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponseStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationRepositorySelection;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssigneeType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValueDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStateReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueTypeColor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLicenseComplianceAlertClosureRequestDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOptionsReviewerReviewerType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdateStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPublicMonitoringAlertWebhookValidity;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPushRulesetBypassExemptionRequestDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryVisibility;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlertResolution;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertDismissalRequestDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserType;
import io.github.piotr_janczukowicz.github.webhook.customproperty.GitHubWebhookOrganizationCustomPropertyValuesEditableBy;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertDependencyRelationship;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertDependencyScope;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertDismissedReason;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertReachabilityReason;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertState;
import io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertWithdrawnAlertState;
import io.github.piotr_janczukowicz.github.webhook.deploymentreview.GitHubWebhookDeploymentReviewApprovedReviewerType;
import io.github.piotr_janczukowicz.github.webhook.deploymentreview.GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus;
import io.github.piotr_janczukowicz.github.webhook.deploymentreview.GitHubWebhookDeploymentReviewRequestedReviewerType;
import io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookDeploymentStatusCreatedCheckRunStatus;
import io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.gollum.GitHubWebhookGollumPageAction;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesClosedIssueState;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesFieldAddedIssueFieldFieldType;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.marketplacepurchase.GitHubWebhookMarketplacePurchasePlanPriceModel;
import io.github.piotr_janczukowicz.github.webhook.member.GitHubWebhookMemberAddedChangesPermissionTo;
import io.github.piotr_janczukowicz.github.webhook.membership.GitHubWebhookMembershipAddedScope;
import io.github.piotr_janczukowicz.github.webhook.membership.GitHubWebhookMembershipRemovedScope;
import io.github.piotr_janczukowicz.github.webhook.mergegroup.GitHubWebhookMergeGroupDestroyedReason;
import io.github.piotr_janczukowicz.github.webhook.meta.GitHubWebhookMetaDeletedHookConfigContentType;
import io.github.piotr_janczukowicz.github.webhook.meta.GitHubWebhookMetaDeletedHookEvent;
import io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty.GitHubWebhookCustomPropertyForOrganizationValuesEditableBy;
import io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest.GitHubWebhookPersonalAccessTokenRequestRepositorySelection;
import io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingHookConfigContentType;
import io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingHookConfigInsecureSslText;
import io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingHookName;
import io.github.piotr_janczukowicz.github.webhook.projectsv2item.GitHubWebhookProjectsV2ItemContentType;
import io.github.piotr_janczukowicz.github.webhook.pullrequest.GitHubWebhookPullRequestDequeuedReason;
import io.github.piotr_janczukowicz.github.webhook.pullrequestreview.GitHubWebhookPullRequestReviewDismissedReviewState;
import io.github.piotr_janczukowicz.github.webhook.release.GitHubWebhookReleaseAssetState;
import io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType;
import io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState;
import io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity;
import io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState;
import io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookTeamAccessSource;
import io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookVulnerabilityPackageEcosystem;
import io.github.piotr_janczukowicz.github.webhook.repositoryimport.GitHubWebhookRepositoryImportStatus;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookActorType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookBranchNamePatternType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeCoverageType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeQualityParametersSeverity;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeQualityType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeScanningToolAlertsThreshold;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeScanningToolSecurityAlertsThreshold;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeScanningType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCommitAuthorEmailPatternType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCommitMessagePatternType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCommitterEmailPatternType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCopilotCodeReviewType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCreationType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookDeletionType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookFileExtensionRestrictionType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookFilePathRestrictionType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookLicenseComplianceScanningType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMaxFilePathLengthType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMaxFileSizeType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMergeQueueParametersGroupingStrategy;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMergeQueueParametersMergeMethod;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMergeQueueType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookNonFastForwardType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookPullRequestType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetBypassActorActorType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetBypassActorBypassMode;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetCurrentUserCanBypass;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetEnforcement;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetSourceType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredDeploymentsType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredLinearHistoryType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredSignaturesType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredStatusChecksType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookReviewerType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookTagNamePatternParametersOperator;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookTagNamePatternType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookUpdateType;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookWorkflowsType;
import io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert.GitHubWebhookRepositoryVulnerabilityAlertAlertState;
import io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert.GitHubWebhookRepositoryVulnerabilityAlertDismissAlertState;
import io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert.GitHubWebhookRepositoryVulnerabilityAlertResolveAlertState;
import io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation.GitHubWebhookSecretScanningAlertLocationCreatedLocationType;
import io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern.GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus;
import io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern.GitHubWebhookSecretScanningCustomPatternDryRunResultStatus;
import io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert.GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod;
import io.github.piotr_janczukowicz.github.webhook.secretscanningscan.GitHubWebhookSecretScanningScanCompletedCustomPatternScope;
import io.github.piotr_janczukowicz.github.webhook.secretscanningscan.GitHubWebhookSecretScanningScanCompletedSource;
import io.github.piotr_janczukowicz.github.webhook.secretscanningscan.GitHubWebhookSecretScanningScanCompletedType;
import io.github.piotr_janczukowicz.github.webhook.status.GitHubWebhookStatusCommitValueVerificationReason;
import io.github.piotr_janczukowicz.github.webhook.status.GitHubWebhookStatusState;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobConclusion;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobStatus;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobStatus;
import io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus;
import io.github.piotr_janczukowicz.github.webhook.workflowrun.GitHubWebhookWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.workflowrun.GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion;
import io.github.piotr_janczukowicz.github.webhook.workflowrun.GitHubWebhookWorkflowRunStatus;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class GitHubWebhookEnumDecodeTest extends BaseMappingTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.branchprotectionrule.GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel",
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.class,
                        "\"__unknown__\"",
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunCheckSuiteConclusion",
                        GitHubWebhookCheckRunCheckSuiteConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckRunCheckSuiteConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunCheckSuiteStatus",
                        GitHubWebhookCheckRunCheckSuiteStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckRunCheckSuiteStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunConclusion",
                        GitHubWebhookCheckRunConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckRunConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunStatus",
                        GitHubWebhookCheckRunStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckRunStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookAppEvent",
                        io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookAppEvent.class,
                        "\"__unknown__\"",
                        io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent",
                        GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookCheckSuiteRequestedCheckSuiteStatus",
                        GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.checksuite.GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent",
                        GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookAlertInstanceState",
                        GitHubWebhookAlertInstanceState.class,
                        "\"__unknown__\"",
                        GitHubWebhookAlertInstanceState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason",
                        GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertClosedByUserAlertState",
                        GitHubWebhookCodeScanningAlertClosedByUserAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertClosedByUserAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertCreatedAlertState",
                        GitHubWebhookCodeScanningAlertCreatedAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertCreatedAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity",
                        GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertFixedAlertState",
                        GitHubWebhookCodeScanningAlertFixedAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertFixedAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason",
                        GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanningalert.GitHubWebhookCodeScanningAlertReopenedByUserAlertState",
                        GitHubWebhookCodeScanningAlertReopenedByUserAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertReopenedByUserAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.codescanninganalysis.GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion",
                        GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppEvent",
                        io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppEvent.class,
                        "\"__unknown__\"",
                        io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions",
                        GitHubWebhookAppPermissionsActions.class,
                        "\"__unknown__\"",
                        GitHubWebhookAppPermissionsActions.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationCopilotRequests",
                        GitHubWebhookAppPermissionsOrganizationCopilotRequests.class,
                        "\"__unknown__\"",
                        GitHubWebhookAppPermissionsOrganizationCopilotRequests.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationProjects",
                        GitHubWebhookAppPermissionsOrganizationProjects.class,
                        "\"__unknown__\"",
                        GitHubWebhookAppPermissionsOrganizationProjects.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsProfile",
                        GitHubWebhookAppPermissionsProfile.class,
                        "\"__unknown__\"",
                        GitHubWebhookAppPermissionsProfile.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion",
                        GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus",
                        GitHubWebhookCheckSuiteCompletedCheckSuiteStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckSuiteCompletedCheckSuiteStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion",
                        GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCodeScanningAlertDismissalRequestDataType",
                        GitHubWebhookCodeScanningAlertDismissalRequestDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningAlertDismissalRequestDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType",
                        GitHubWebhookCreateRefType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCreateRefType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertDismissalRequestDataType",
                        GitHubWebhookDependabotAlertDismissalRequestDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertDismissalRequestDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType",
                        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion",
                        io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion
                                .class,
                        "\"__unknown__\"",
                        io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion
                                .UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunStatus",
                        GitHubWebhookDeploymentWorkflowRunStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeploymentWorkflowRunStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionState",
                        GitHubWebhookDiscussionState.class,
                        "\"__unknown__\"",
                        GitHubWebhookDiscussionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionStateReason",
                        GitHubWebhookDiscussionStateReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookDiscussionStateReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestMetadataReason",
                        GitHubWebhookExemptionRequestMetadataReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookExemptionRequestMetadataReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestRequestType",
                        GitHubWebhookExemptionRequestRequestType.class,
                        "\"__unknown__\"",
                        GitHubWebhookExemptionRequestRequestType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestStatus",
                        GitHubWebhookExemptionRequestStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookExemptionRequestStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionResponseStatus",
                        GitHubWebhookExemptionResponseStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookExemptionResponseStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus",
                        GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationRepositorySelection",
                        GitHubWebhookInstallationRepositorySelection.class,
                        "\"__unknown__\"",
                        GitHubWebhookInstallationRepositorySelection.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason",
                        GitHubWebhookIssueActiveLockReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueActiveLockReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssigneeType",
                        GitHubWebhookIssueAssigneeType.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueAssigneeType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation",
                        GitHubWebhookIssueAuthorAssociation.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueAuthorAssociation.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent",
                        GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValueDataType",
                        GitHubWebhookIssueFieldValueDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueFieldValueDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStateReason",
                        GitHubWebhookIssueStateReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueStateReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueTypeColor",
                        GitHubWebhookIssueTypeColor.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssueTypeColor.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLicenseComplianceAlertClosureRequestDataType",
                        GitHubWebhookLicenseComplianceAlertClosureRequestDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookLicenseComplianceAlertClosureRequestDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState",
                        GitHubWebhookMilestoneState.class,
                        "\"__unknown__\"",
                        GitHubWebhookMilestoneState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOptionsReviewerReviewerType",
                        GitHubWebhookOptionsReviewerReviewerType.class,
                        "\"__unknown__\"",
                        GitHubWebhookOptionsReviewerReviewerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertySourceType",
                        GitHubWebhookOrganizationCustomPropertySourceType.class,
                        "\"__unknown__\"",
                        GitHubWebhookOrganizationCustomPropertySourceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationCustomPropertyValueType",
                        GitHubWebhookOrganizationCustomPropertyValueType.class,
                        "\"__unknown__\"",
                        GitHubWebhookOrganizationCustomPropertyValueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdateStatus",
                        GitHubWebhookProjectsV2StatusUpdateStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookProjectsV2StatusUpdateStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPublicMonitoringAlertWebhookValidity",
                        GitHubWebhookPublicMonitoringAlertWebhookValidity.class,
                        "\"__unknown__\"",
                        GitHubWebhookPublicMonitoringAlertWebhookValidity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod",
                        GitHubWebhookPullRequestAutoMergeMergeMethod.class,
                        "\"__unknown__\"",
                        GitHubWebhookPullRequestAutoMergeMergeMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSide",
                        GitHubWebhookPullRequestReviewCommentSide.class,
                        "\"__unknown__\"",
                        GitHubWebhookPullRequestReviewCommentSide.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentSubjectType",
                        GitHubWebhookPullRequestReviewCommentSubjectType.class,
                        "\"__unknown__\"",
                        GitHubWebhookPullRequestReviewCommentSubjectType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPushRulesetBypassExemptionRequestDataType",
                        GitHubWebhookPushRulesetBypassExemptionRequestDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookPushRulesetBypassExemptionRequestDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage",
                        GitHubWebhookRepositoryMergeCommitMessage.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryMergeCommitMessage.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle",
                        GitHubWebhookRepositoryMergeCommitTitle.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryMergeCommitTitle.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy",
                        GitHubWebhookRepositoryPullRequestCreationPolicy.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryPullRequestCreationPolicy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage",
                        GitHubWebhookRepositorySquashMergeCommitMessage.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositorySquashMergeCommitMessage.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle",
                        GitHubWebhookRepositorySquashMergeCommitTitle.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositorySquashMergeCommitTitle.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryVisibility",
                        GitHubWebhookRepositoryVisibility.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlertResolution",
                        GitHubWebhookSecretScanningAlertCreatedAlertResolution.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningAlertCreatedAlertResolution.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory",
                        GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason",
                        GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningAlertDismissalRequestDataType",
                        GitHubWebhookSecretScanningAlertDismissalRequestDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningAlertDismissalRequestDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType",
                        GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode",
                        GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting",
                        GitHubWebhookTeamNotificationSetting.class,
                        "\"__unknown__\"",
                        GitHubWebhookTeamNotificationSetting.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy",
                        GitHubWebhookTeamPrivacy.class,
                        "\"__unknown__\"",
                        GitHubWebhookTeamPrivacy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType",
                        GitHubWebhookTeamType.class,
                        "\"__unknown__\"",
                        GitHubWebhookTeamType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserType",
                        GitHubWebhookUserType.class,
                        "\"__unknown__\"",
                        GitHubWebhookUserType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.customproperty.GitHubWebhookOrganizationCustomPropertyValuesEditableBy",
                        GitHubWebhookOrganizationCustomPropertyValuesEditableBy.class,
                        "\"__unknown__\"",
                        GitHubWebhookOrganizationCustomPropertyValuesEditableBy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertDismissalRequestStatus",
                        GitHubWebhookDependabotAlertDismissalRequestStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertDismissalRequestStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertDependencyRelationship",
                        GitHubWebhookDependabotAlertFixedAlertDependencyRelationship.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertDependencyRelationship.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertDependencyScope",
                        GitHubWebhookDependabotAlertFixedAlertDependencyScope.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertDependencyScope.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertDismissedReason",
                        GitHubWebhookDependabotAlertFixedAlertDismissedReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertDismissedReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertReachabilityReason",
                        GitHubWebhookDependabotAlertFixedAlertReachabilityReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertReachabilityReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict",
                        GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification",
                        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity",
                        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertFixedAlertState",
                        GitHubWebhookDependabotAlertFixedAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertFixedAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.dependabotalert.GitHubWebhookDependabotAlertWithdrawnAlertState",
                        GitHubWebhookDependabotAlertWithdrawnAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookDependabotAlertWithdrawnAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deployment.GitHubWebhookAppEvent",
                        io.github.piotr_janczukowicz.github.webhook.deployment.GitHubWebhookAppEvent.class,
                        "\"__unknown__\"",
                        io.github.piotr_janczukowicz.github.webhook.deployment.GitHubWebhookAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentreview.GitHubWebhookDeploymentReviewApprovedReviewerType",
                        GitHubWebhookDeploymentReviewApprovedReviewerType.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeploymentReviewApprovedReviewerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentreview.GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus",
                        GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeploymentReviewRejectedWorkflowRunStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentreview.GitHubWebhookDeploymentReviewRequestedReviewerType",
                        GitHubWebhookDeploymentReviewRequestedReviewerType.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeploymentReviewRequestedReviewerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookAppEvent",
                        io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookAppEvent.class,
                        "\"__unknown__\"",
                        io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookAppEvent
                                .UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookDeploymentStatusCreatedCheckRunStatus",
                        GitHubWebhookDeploymentStatusCreatedCheckRunStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeploymentStatusCreatedCheckRunStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent",
                        GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.deploymentstatus.GitHubWebhookDeploymentWorkflowRunConclusion",
                        io.github.piotr_janczukowicz.github.webhook.deploymentstatus
                                .GitHubWebhookDeploymentWorkflowRunConclusion.class,
                        "\"__unknown__\"",
                        io.github.piotr_janczukowicz.github.webhook.deploymentstatus
                                .GitHubWebhookDeploymentWorkflowRunConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.gollum.GitHubWebhookGollumPageAction",
                        GitHubWebhookGollumPageAction.class,
                        "\"__unknown__\"",
                        GitHubWebhookGollumPageAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent",
                        GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesClosedIssueState",
                        GitHubWebhookIssuesClosedIssueState.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesClosedIssueState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent",
                        GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent",
                        GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesFieldAddedIssueFieldFieldType",
                        GitHubWebhookIssuesFieldAddedIssueFieldFieldType.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesFieldAddedIssueFieldFieldType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent",
                        GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.issues.GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent",
                        GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.marketplacepurchase.GitHubWebhookMarketplacePurchasePlanPriceModel",
                        GitHubWebhookMarketplacePurchasePlanPriceModel.class,
                        "\"__unknown__\"",
                        GitHubWebhookMarketplacePurchasePlanPriceModel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.member.GitHubWebhookMemberAddedChangesPermissionTo",
                        GitHubWebhookMemberAddedChangesPermissionTo.class,
                        "\"__unknown__\"",
                        GitHubWebhookMemberAddedChangesPermissionTo.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.membership.GitHubWebhookMembershipAddedScope",
                        GitHubWebhookMembershipAddedScope.class,
                        "\"__unknown__\"",
                        GitHubWebhookMembershipAddedScope.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.membership.GitHubWebhookMembershipRemovedScope",
                        GitHubWebhookMembershipRemovedScope.class,
                        "\"__unknown__\"",
                        GitHubWebhookMembershipRemovedScope.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.mergegroup.GitHubWebhookMergeGroupDestroyedReason",
                        GitHubWebhookMergeGroupDestroyedReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookMergeGroupDestroyedReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.meta.GitHubWebhookMetaDeletedHookConfigContentType",
                        GitHubWebhookMetaDeletedHookConfigContentType.class,
                        "\"__unknown__\"",
                        GitHubWebhookMetaDeletedHookConfigContentType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.meta.GitHubWebhookMetaDeletedHookEvent",
                        GitHubWebhookMetaDeletedHookEvent.class,
                        "\"__unknown__\"",
                        GitHubWebhookMetaDeletedHookEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty.GitHubWebhookCustomPropertyForOrganizationValuesEditableBy",
                        GitHubWebhookCustomPropertyForOrganizationValuesEditableBy.class,
                        "\"__unknown__\"",
                        GitHubWebhookCustomPropertyForOrganizationValuesEditableBy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest.GitHubWebhookPersonalAccessTokenRequestRepositorySelection",
                        GitHubWebhookPersonalAccessTokenRequestRepositorySelection.class,
                        "\"__unknown__\"",
                        GitHubWebhookPersonalAccessTokenRequestRepositorySelection.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingHookConfigContentType",
                        GitHubWebhookPingHookConfigContentType.class,
                        "\"__unknown__\"",
                        GitHubWebhookPingHookConfigContentType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingHookConfigInsecureSslText",
                        GitHubWebhookPingHookConfigInsecureSslText.class,
                        "\"__unknown__\"",
                        GitHubWebhookPingHookConfigInsecureSslText.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingHookName",
                        GitHubWebhookPingHookName.class,
                        "\"__unknown__\"",
                        GitHubWebhookPingHookName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.projectsv2item.GitHubWebhookProjectsV2ItemContentType",
                        GitHubWebhookProjectsV2ItemContentType.class,
                        "\"__unknown__\"",
                        GitHubWebhookProjectsV2ItemContentType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.pullrequest.GitHubWebhookPullRequestDequeuedReason",
                        GitHubWebhookPullRequestDequeuedReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookPullRequestDequeuedReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.pullrequestreview.GitHubWebhookPullRequestReviewDismissedReviewState",
                        GitHubWebhookPullRequestReviewDismissedReviewState.class,
                        "\"__unknown__\"",
                        GitHubWebhookPullRequestReviewDismissedReviewState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.release.GitHubWebhookReleaseAssetState",
                        GitHubWebhookReleaseAssetState.class,
                        "\"__unknown__\"",
                        GitHubWebhookReleaseAssetState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookTeamAccessSource",
                        GitHubWebhookTeamAccessSource.class,
                        "\"__unknown__\"",
                        GitHubWebhookTeamAccessSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryadvisory.GitHubWebhookVulnerabilityPackageEcosystem",
                        GitHubWebhookVulnerabilityPackageEcosystem.class,
                        "\"__unknown__\"",
                        GitHubWebhookVulnerabilityPackageEcosystem.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryimport.GitHubWebhookRepositoryImportStatus",
                        GitHubWebhookRepositoryImportStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryImportStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookActorType",
                        GitHubWebhookActorType.class,
                        "\"__unknown__\"",
                        GitHubWebhookActorType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookBranchNamePatternType",
                        GitHubWebhookBranchNamePatternType.class,
                        "\"__unknown__\"",
                        GitHubWebhookBranchNamePatternType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeCoverageType",
                        GitHubWebhookCodeCoverageType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeCoverageType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeQualityParametersSeverity",
                        GitHubWebhookCodeQualityParametersSeverity.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeQualityParametersSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeQualityType",
                        GitHubWebhookCodeQualityType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeQualityType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeScanningToolAlertsThreshold",
                        GitHubWebhookCodeScanningToolAlertsThreshold.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningToolAlertsThreshold.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeScanningToolSecurityAlertsThreshold",
                        GitHubWebhookCodeScanningToolSecurityAlertsThreshold.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningToolSecurityAlertsThreshold.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCodeScanningType",
                        GitHubWebhookCodeScanningType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCodeScanningType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCommitAuthorEmailPatternType",
                        GitHubWebhookCommitAuthorEmailPatternType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCommitAuthorEmailPatternType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCommitMessagePatternType",
                        GitHubWebhookCommitMessagePatternType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCommitMessagePatternType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCommitterEmailPatternType",
                        GitHubWebhookCommitterEmailPatternType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCommitterEmailPatternType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCopilotCodeReviewType",
                        GitHubWebhookCopilotCodeReviewType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCopilotCodeReviewType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookCreationType",
                        GitHubWebhookCreationType.class,
                        "\"__unknown__\"",
                        GitHubWebhookCreationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookDeletionType",
                        GitHubWebhookDeletionType.class,
                        "\"__unknown__\"",
                        GitHubWebhookDeletionType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookFileExtensionRestrictionType",
                        GitHubWebhookFileExtensionRestrictionType.class,
                        "\"__unknown__\"",
                        GitHubWebhookFileExtensionRestrictionType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookFilePathRestrictionType",
                        GitHubWebhookFilePathRestrictionType.class,
                        "\"__unknown__\"",
                        GitHubWebhookFilePathRestrictionType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookLicenseComplianceScanningType",
                        GitHubWebhookLicenseComplianceScanningType.class,
                        "\"__unknown__\"",
                        GitHubWebhookLicenseComplianceScanningType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMaxFilePathLengthType",
                        GitHubWebhookMaxFilePathLengthType.class,
                        "\"__unknown__\"",
                        GitHubWebhookMaxFilePathLengthType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMaxFileSizeType",
                        GitHubWebhookMaxFileSizeType.class,
                        "\"__unknown__\"",
                        GitHubWebhookMaxFileSizeType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMergeQueueParametersGroupingStrategy",
                        GitHubWebhookMergeQueueParametersGroupingStrategy.class,
                        "\"__unknown__\"",
                        GitHubWebhookMergeQueueParametersGroupingStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMergeQueueParametersMergeMethod",
                        GitHubWebhookMergeQueueParametersMergeMethod.class,
                        "\"__unknown__\"",
                        GitHubWebhookMergeQueueParametersMergeMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookMergeQueueType",
                        GitHubWebhookMergeQueueType.class,
                        "\"__unknown__\"",
                        GitHubWebhookMergeQueueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookNonFastForwardType",
                        GitHubWebhookNonFastForwardType.class,
                        "\"__unknown__\"",
                        GitHubWebhookNonFastForwardType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookPullRequestType",
                        GitHubWebhookPullRequestType.class,
                        "\"__unknown__\"",
                        GitHubWebhookPullRequestType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetBypassActorActorType",
                        GitHubWebhookRepositoryRulesetBypassActorActorType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetBypassActorActorType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetBypassActorBypassMode",
                        GitHubWebhookRepositoryRulesetBypassActorBypassMode.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetBypassActorBypassMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetCurrentUserCanBypass",
                        GitHubWebhookRepositoryRulesetCurrentUserCanBypass.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetCurrentUserCanBypass.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetEnforcement",
                        GitHubWebhookRepositoryRulesetEnforcement.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetEnforcement.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource",
                        GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetSourceType",
                        GitHubWebhookRepositoryRulesetSourceType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetSourceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetTarget",
                        GitHubWebhookRepositoryRulesetTarget.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryRulesetTarget.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredDeploymentsType",
                        GitHubWebhookRequiredDeploymentsType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRequiredDeploymentsType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredLinearHistoryType",
                        GitHubWebhookRequiredLinearHistoryType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRequiredLinearHistoryType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredSignaturesType",
                        GitHubWebhookRequiredSignaturesType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRequiredSignaturesType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRequiredStatusChecksType",
                        GitHubWebhookRequiredStatusChecksType.class,
                        "\"__unknown__\"",
                        GitHubWebhookRequiredStatusChecksType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookReviewerType",
                        GitHubWebhookReviewerType.class,
                        "\"__unknown__\"",
                        GitHubWebhookReviewerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookTagNamePatternParametersOperator",
                        GitHubWebhookTagNamePatternParametersOperator.class,
                        "\"__unknown__\"",
                        GitHubWebhookTagNamePatternParametersOperator.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookTagNamePatternType",
                        GitHubWebhookTagNamePatternType.class,
                        "\"__unknown__\"",
                        GitHubWebhookTagNamePatternType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookUpdateType",
                        GitHubWebhookUpdateType.class,
                        "\"__unknown__\"",
                        GitHubWebhookUpdateType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookWorkflowsType",
                        GitHubWebhookWorkflowsType.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowsType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert.GitHubWebhookRepositoryVulnerabilityAlertAlertState",
                        GitHubWebhookRepositoryVulnerabilityAlertAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryVulnerabilityAlertAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert.GitHubWebhookRepositoryVulnerabilityAlertDismissAlertState",
                        GitHubWebhookRepositoryVulnerabilityAlertDismissAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryVulnerabilityAlertDismissAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert.GitHubWebhookRepositoryVulnerabilityAlertResolveAlertState",
                        GitHubWebhookRepositoryVulnerabilityAlertResolveAlertState.class,
                        "\"__unknown__\"",
                        GitHubWebhookRepositoryVulnerabilityAlertResolveAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation.GitHubWebhookSecretScanningAlertLocationCreatedLocationType",
                        GitHubWebhookSecretScanningAlertLocationCreatedLocationType.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningAlertLocationCreatedLocationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern.GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus",
                        GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern.GitHubWebhookSecretScanningCustomPatternDryRunResultStatus",
                        GitHubWebhookSecretScanningCustomPatternDryRunResultStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningCustomPatternDryRunResultStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert.GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod",
                        GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod.class,
                        "\"__unknown__\"",
                        GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningscan.GitHubWebhookSecretScanningScanCompletedCustomPatternScope",
                        GitHubWebhookSecretScanningScanCompletedCustomPatternScope.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningScanCompletedCustomPatternScope.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningscan.GitHubWebhookSecretScanningScanCompletedSource",
                        GitHubWebhookSecretScanningScanCompletedSource.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningScanCompletedSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.secretscanningscan.GitHubWebhookSecretScanningScanCompletedType",
                        GitHubWebhookSecretScanningScanCompletedType.class,
                        "\"__unknown__\"",
                        GitHubWebhookSecretScanningScanCompletedType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.status.GitHubWebhookStatusCommitValueVerificationReason",
                        GitHubWebhookStatusCommitValueVerificationReason.class,
                        "\"__unknown__\"",
                        GitHubWebhookStatusCommitValueVerificationReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.status.GitHubWebhookStatusState",
                        GitHubWebhookStatusState.class,
                        "\"__unknown__\"",
                        GitHubWebhookStatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobConclusion",
                        GitHubWebhookWorkflowJobConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobStatus",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus",
                        GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobStatus",
                        GitHubWebhookWorkflowJobStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowjob.GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus",
                        GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowrun.GitHubWebhookWorkflowRunConclusion",
                        GitHubWebhookWorkflowRunConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowRunConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowrun.GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion",
                        GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowRunInProgressWorkflowRunConclusion.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.webhook.workflowrun.GitHubWebhookWorkflowRunStatus",
                        GitHubWebhookWorkflowRunStatus.class,
                        "\"__unknown__\"",
                        GitHubWebhookWorkflowRunStatus.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final Class<?> type, final String json, final Object unrecognized) {
        final Object decoded = codec().decode(json.getBytes(StandardCharsets.UTF_8), type);

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
