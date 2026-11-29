package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void webhookAdvisoryVulnerabilityFirstPatchedVersion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAdvisoryVulnerabilityFirstPatchedVersion fixture =
                CommonCatalogFixtures.webhookAdvisoryVulnerabilityFirstPatchedVersion();

        assertThat(GitHubWebhookAdvisoryVulnerabilityFirstPatchedVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAppPermissions fixture = CommonCatalogFixtures.webhookAppPermissions();

        assertThat(GitHubWebhookAppPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookAutoMerge_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAutoMerge fixture = CommonCatalogFixtures.webhookAutoMerge();

        assertThat(GitHubWebhookAutoMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunPullRequest fixture = CommonCatalogFixtures.webhookCheckRunPullRequest();

        assertThat(GitHubWebhookCheckRunPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunPullRequestBase fixture = CommonCatalogFixtures.webhookCheckRunPullRequestBase();

        assertThat(GitHubWebhookCheckRunPullRequestBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertDismissalRequestData_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertDismissalRequestData fixture =
                CommonCatalogFixtures.webhookCodeScanningAlertDismissalRequestData();

        assertThat(GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCommitter_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCommitter fixture = CommonCatalogFixtures.webhookCommitter();

        assertThat(GitHubWebhookCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCustomPropertyDeletedDefinition_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyDeletedDefinition fixture =
                CommonCatalogFixtures.webhookCustomPropertyDeletedDefinition();

        assertThat(GitHubWebhookCustomPropertyDeletedDefinitionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCustomPropertyValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyValue fixture = CommonCatalogFixtures.webhookCustomPropertyValue();

        assertThat(GitHubWebhookCustomPropertyValueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertDismissalRequestData_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertDismissalRequestData fixture =
                CommonCatalogFixtures.webhookDependabotAlertDismissalRequestData();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertDismissalRequestDataItem_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertDismissalRequestDataItem fixture =
                CommonCatalogFixtures.webhookDependabotAlertDismissalRequestDataItem();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertDependencyPackage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertDependencyPackage fixture =
                CommonCatalogFixtures.webhookDependabotAlertFixedAlertDependencyPackage();

        assertThat(GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier fixture =
                CommonCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeployment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployment fixture = CommonCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewApprovedApprover_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewApprovedApprover fixture =
                CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover();

        assertThat(GitHubWebhookDeploymentReviewApprovedApproverBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentWorkflowRunHeadRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentWorkflowRunHeadRepository fixture =
                CommonCatalogFixtures.webhookDeploymentWorkflowRunHeadRepository();

        assertThat(GitHubWebhookDeploymentWorkflowRunHeadRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentWorkflowRunReferencedWorkflow_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentWorkflowRunReferencedWorkflow fixture =
                CommonCatalogFixtures.webhookDeploymentWorkflowRunReferencedWorkflow();

        assertThat(GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussion fixture = CommonCatalogFixtures.webhookDiscussion();

        assertThat(GitHubWebhookDiscussionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCategory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCategory fixture = CommonCatalogFixtures.webhookDiscussionCategory();

        assertThat(GitHubWebhookDiscussionCategoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubWebhookEnterprise fixture = CommonCatalogFixtures.webhookEnterprise();

        assertThat(GitHubWebhookEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookExemptionRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequest fixture = CommonCatalogFixtures.webhookExemptionRequest();

        assertThat(GitHubWebhookExemptionRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookExemptionRequestMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionRequestMetadata fixture = CommonCatalogFixtures.webhookExemptionRequestMetadata();

        assertThat(GitHubWebhookExemptionRequestMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookExemptionResponse_shouldEqualItsBuilderCopy() {
        final GitHubWebhookExemptionResponse fixture = CommonCatalogFixtures.webhookExemptionResponse();

        assertThat(GitHubWebhookExemptionResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookForkRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookForkRepository fixture = CommonCatalogFixtures.webhookForkRepository();

        assertThat(GitHubWebhookForkRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookFullRepositorySecurityAndAnalysis_shouldEqualItsBuilderCopy() {
        final GitHubWebhookFullRepositorySecurityAndAnalysis fixture =
                CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysis();

        assertThat(GitHubWebhookFullRepositorySecurityAndAnalysisBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookFullRepositorySecurityAndAnalysisAdvancedSecurity_shouldEqualItsBuilderCopy() {
        final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity fixture =
                CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysisAdvancedSecurity();

        assertThat(GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookGitHubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookGitHubApp fixture = CommonCatalogFixtures.webhookGitHubApp();

        assertThat(GitHubWebhookGitHubAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookGitHubAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookGitHubAppPermissions fixture = CommonCatalogFixtures.webhookGitHubAppPermissions();

        assertThat(GitHubWebhookGitHubAppPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookInstallation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallation fixture = CommonCatalogFixtures.webhookInstallation();

        assertThat(GitHubWebhookInstallationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookInstallationCreatedRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookInstallationCreatedRepository fixture =
                CommonCatalogFixtures.webhookInstallationCreatedRepository();

        assertThat(GitHubWebhookInstallationCreatedRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssue fixture = CommonCatalogFixtures.webhookIssue();

        assertThat(GitHubWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueAssignee_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueAssignee fixture = CommonCatalogFixtures.webhookIssueAssignee();

        assertThat(GitHubWebhookIssueAssigneeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueComment fixture = CommonCatalogFixtures.webhookIssueComment();

        assertThat(GitHubWebhookIssueCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentEditedChanges fixture = CommonCatalogFixtures.webhookIssueCommentEditedChanges();

        assertThat(GitHubWebhookIssueCommentEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentEditedIssuePerformedViaGithubAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions fixture =
                CommonCatalogFixtures.webhookIssueCommentEditedIssuePerformedViaGithubAppPermissions();

        assertThat(GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueDependenciesSummary_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueDependenciesSummary fixture = CommonCatalogFixtures.webhookIssueDependenciesSummary();

        assertThat(GitHubWebhookIssueDependenciesSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueFieldValue fixture = CommonCatalogFixtures.webhookIssueFieldValue();

        assertThat(GitHubWebhookIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueFieldValueMultiSelectOption_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueFieldValueMultiSelectOption fixture =
                CommonCatalogFixtures.webhookIssueFieldValueMultiSelectOption();

        assertThat(GitHubWebhookIssueFieldValueMultiSelectOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueLabel_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueLabel fixture = CommonCatalogFixtures.webhookIssueLabel();

        assertThat(GitHubWebhookIssueLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuePerformedViaGithubApp fixture =
                CommonCatalogFixtures.webhookIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuePullRequest fixture = CommonCatalogFixtures.webhookIssuePullRequest();

        assertThat(GitHubWebhookIssuePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueReactions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueReactions fixture = CommonCatalogFixtures.webhookIssueReactions();

        assertThat(GitHubWebhookIssueReactionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueStatus_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueStatus fixture = CommonCatalogFixtures.webhookIssueStatus();

        assertThat(GitHubWebhookIssueStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueType_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueType fixture = CommonCatalogFixtures.webhookIssueType();

        assertThat(GitHubWebhookIssueTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssuesEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesEditedChanges fixture = CommonCatalogFixtures.webhookIssuesEditedChanges();

        assertThat(GitHubWebhookIssuesEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesEditedChangesBody_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesEditedChangesBody fixture = CommonCatalogFixtures.webhookIssuesEditedChangesBody();

        assertThat(GitHubWebhookIssuesEditedChangesBodyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesEditedIssueAssignee_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesEditedIssueAssignee fixture = CommonCatalogFixtures.webhookIssuesEditedIssueAssignee();

        assertThat(GitHubWebhookIssuesEditedIssueAssigneeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLockedIssuePerformedViaGithubAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions fixture =
                CommonCatalogFixtures.webhookIssuesLockedIssuePerformedViaGithubAppPermissions();

        assertThat(GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesReopenedIssuePerformedViaGithubAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissions fixture =
                CommonCatalogFixtures.webhookIssuesReopenedIssuePerformedViaGithubAppPermissions();

        assertThat(GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLabel_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabel fixture = CommonCatalogFixtures.webhookLabel();

        assertThat(GitHubWebhookLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookLicense_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLicense fixture = CommonCatalogFixtures.webhookLicense();

        assertThat(GitHubWebhookLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookLicenseComplianceAlertClosureRequestData_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLicenseComplianceAlertClosureRequestData fixture =
                CommonCatalogFixtures.webhookLicenseComplianceAlertClosureRequestData();

        assertThat(GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLicenseSimple_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLicenseSimple fixture = CommonCatalogFixtures.webhookLicenseSimple();

        assertThat(GitHubWebhookLicenseSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookLink_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLink fixture = CommonCatalogFixtures.webhookLink();

        assertThat(GitHubWebhookLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMemberEditedChangesPermission_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberEditedChangesPermission fixture =
                CommonCatalogFixtures.webhookMemberEditedChangesPermission();

        assertThat(GitHubWebhookMemberEditedChangesPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestone fixture = CommonCatalogFixtures.webhookMilestone();

        assertThat(GitHubWebhookMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMinimizedIssueComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMinimizedIssueComment fixture = CommonCatalogFixtures.webhookMinimizedIssueComment();

        assertThat(GitHubWebhookMinimizedIssueCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationSimple_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationSimple fixture = CommonCatalogFixtures.webhookOrganizationSimple();

        assertThat(GitHubWebhookOrganizationSimpleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackagePublishedPackagePackageVersionPackageFile_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackagePublishedPackagePackageVersionPackageFile fixture =
                CommonCatalogFixtures.webhookPackagePublishedPackagePackageVersionPackageFile();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageUpdatedPackagePackageVersionDockerMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata fixture =
                CommonCatalogFixtures.webhookPackageUpdatedPackagePackageVersionDockerMetadata();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageVersionContainerMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageVersionContainerMetadata fixture =
                CommonCatalogFixtures.webhookPackageVersionContainerMetadata();

        assertThat(GitHubWebhookPackageVersionContainerMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPackageVersionContainerMetadataTag_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPackageVersionContainerMetadataTag fixture =
                CommonCatalogFixtures.webhookPackageVersionContainerMetadataTag();

        assertThat(GitHubWebhookPackageVersionContainerMetadataTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPinnedIssueComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPinnedIssueComment fixture = CommonCatalogFixtures.webhookPinnedIssueComment();

        assertThat(GitHubWebhookPinnedIssueCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectCardEditedChangesNote_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectCardEditedChangesNote fixture =
                CommonCatalogFixtures.webhookProjectCardEditedChangesNote();

        assertThat(GitHubWebhookProjectCardEditedChangesNoteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2StatusUpdate_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2StatusUpdate fixture = CommonCatalogFixtures.webhookProjectsV2StatusUpdate();

        assertThat(GitHubWebhookProjectsV2StatusUpdateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestAutoMerge_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestAutoMerge fixture = CommonCatalogFixtures.webhookPullRequestAutoMerge();

        assertThat(GitHubWebhookPullRequestAutoMergeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestBase fixture = CommonCatalogFixtures.webhookPullRequestBase();

        assertThat(GitHubWebhookPullRequestBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLabel_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLabel fixture = CommonCatalogFixtures.webhookPullRequestLabel();

        assertThat(GitHubWebhookPullRequestLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLabeledLabel_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLabeledLabel fixture = CommonCatalogFixtures.webhookPullRequestLabeledLabel();

        assertThat(GitHubWebhookPullRequestLabeledLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLinks_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLinks fixture = CommonCatalogFixtures.webhookPullRequestLinks();

        assertThat(GitHubWebhookPullRequestLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestLockedPullRequestRequestedReviewersTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam fixture =
                CommonCatalogFixtures.webhookPullRequestLockedPullRequestRequestedReviewersTeam();

        assertThat(GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestMilestone fixture = CommonCatalogFixtures.webhookPullRequestMilestone();

        assertThat(GitHubWebhookPullRequestMilestoneBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam fixture =
                CommonCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentLinks_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentLinks fixture =
                CommonCatalogFixtures.webhookPullRequestReviewCommentLinks();

        assertThat(GitHubWebhookPullRequestReviewCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestStack_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestStack fixture = CommonCatalogFixtures.webhookPullRequestStack();

        assertThat(GitHubWebhookPullRequestStackBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestStackBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestStackBase fixture = CommonCatalogFixtures.webhookPullRequestStackBase();

        assertThat(GitHubWebhookPullRequestStackBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPushRulesetBypassExemptionRequestData_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPushRulesetBypassExemptionRequestData fixture =
                CommonCatalogFixtures.webhookPushRulesetBypassExemptionRequestData();

        assertThat(GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPushRulesetBypassExemptionRequestDataItem_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPushRulesetBypassExemptionRequestDataItem fixture =
                CommonCatalogFixtures.webhookPushRulesetBypassExemptionRequestDataItem();

        assertThat(GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReactions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReactions fixture = CommonCatalogFixtures.webhookReactions();

        assertThat(GitHubWebhookReactionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRepoRef_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepoRef fixture = CommonCatalogFixtures.webhookRepoRef();

        assertThat(GitHubWebhookRepoRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepository fixture = CommonCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryCodeSearchIndexStatus_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryCodeSearchIndexStatus fixture =
                CommonCatalogFixtures.webhookRepositoryCodeSearchIndexStatus();

        assertThat(GitHubWebhookRepositoryCodeSearchIndexStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryEditedChangesTopics_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryEditedChangesTopics fixture =
                CommonCatalogFixtures.webhookRepositoryEditedChangesTopics();

        assertThat(GitHubWebhookRepositoryEditedChangesTopicsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryPermissions fixture = CommonCatalogFixtures.webhookRepositoryPermissions();

        assertThat(GitHubWebhookRepositoryPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTemplateRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTemplateRepository fixture =
                CommonCatalogFixtures.webhookRepositoryTemplateRepository();

        assertThat(GitHubWebhookRepositoryTemplateRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTemplateRepositoryOwner_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTemplateRepositoryOwner fixture =
                CommonCatalogFixtures.webhookRepositoryTemplateRepositoryOwner();

        assertThat(GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryTemplateRepositoryPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryTemplateRepositoryPermissions fixture =
                CommonCatalogFixtures.webhookRepositoryTemplateRepositoryPermissions();

        assertThat(GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReviewComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReviewComment fixture = CommonCatalogFixtures.webhookReviewComment();

        assertThat(GitHubWebhookReviewCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRubyGemsMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRubyGemsMetadata fixture = CommonCatalogFixtures.webhookRubyGemsMetadata();

        assertThat(GitHubWebhookRubyGemsMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRubyGemsMetadataVersionInfo_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRubyGemsMetadataVersionInfo fixture =
                CommonCatalogFixtures.webhookRubyGemsMetadataVersionInfo();

        assertThat(GitHubWebhookRubyGemsMetadataVersionInfoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertCreatedAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertCreatedAlert fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert();

        assertThat(GitHubWebhookSecretScanningAlertCreatedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertCreatedAlertMetadata_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertCreatedAlertMetadata fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlertMetadata();

        assertThat(GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertDismissalRequestData_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertDismissalRequestData fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertDismissalRequestData();

        assertThat(GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningAlertDismissalRequestDataItem_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningAlertDismissalRequestDataItem fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertDismissalRequestDataItem();

        assertThat(GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPushProtectionExemptionRequestData_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPushProtectionExemptionRequestData fixture =
                CommonCatalogFixtures.webhookSecretScanningPushProtectionExemptionRequestData();

        assertThat(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPushProtectionExemptionRequestDataItem_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem fixture =
                CommonCatalogFixtures.webhookSecretScanningPushProtectionExemptionRequestDataItem();

        assertThat(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPushProtectionExemptionRequestDataItemLocation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation fixture =
                CommonCatalogFixtures.webhookSecretScanningPushProtectionExemptionRequestDataItemLocation();

        assertThat(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3 fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3Builder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions fixture =
                CommonCatalogFixtures.webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions();

        assertThat(GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer fixture =
                CommonCatalogFixtures.webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer();

        assertThat(GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimpleCommit_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimpleCommit fixture = CommonCatalogFixtures.webhookSimpleCommit();

        assertThat(GitHubWebhookSimpleCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookSimpleInstallation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimpleInstallation fixture = CommonCatalogFixtures.webhookSimpleInstallation();

        assertThat(GitHubWebhookSimpleInstallationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestRequestedReviewersTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestRequestedReviewersTeam fixture =
                CommonCatalogFixtures.webhookSimplePullRequestRequestedReviewersTeam();

        assertThat(GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimpleUser_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimpleUser fixture = CommonCatalogFixtures.webhookSimpleUser();

        assertThat(GitHubWebhookSimpleUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookSubIssuesSummary_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSubIssuesSummary fixture = CommonCatalogFixtures.webhookSubIssuesSummary();

        assertThat(GitHubWebhookSubIssuesSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeam fixture = CommonCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamParent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamParent fixture = CommonCatalogFixtures.webhookTeamParent();

        assertThat(GitHubWebhookTeamParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamSimple_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamSimple fixture = CommonCatalogFixtures.webhookTeamSimple();

        assertThat(GitHubWebhookTeamSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookUser_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUser fixture = CommonCatalogFixtures.webhookUser();

        assertThat(GitHubWebhookUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookUserWithoutViewType_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUserWithoutViewType fixture = CommonCatalogFixtures.webhookUserWithoutViewType();

        assertThat(GitHubWebhookUserWithoutViewTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflow_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflow fixture = CommonCatalogFixtures.webhookWorkflow();

        assertThat(GitHubWebhookWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
