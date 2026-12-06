package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAdvisoryVulnerabilityFirstPatchedVersionIsCopied() {
        final GitHubWebhookAdvisoryVulnerabilityFirstPatchedVersion fixture =
                CommonCatalogFixtures.webhookAdvisoryVulnerabilityFirstPatchedVersion();

        assertThat(GitHubWebhookAdvisoryVulnerabilityFirstPatchedVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppPermissionsIsCopied() {
        final GitHubWebhookAppPermissions fixture = CommonCatalogFixtures.webhookAppPermissions();

        assertThat(GitHubWebhookAppPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAutoMergeIsCopied() {
        final GitHubWebhookAutoMerge fixture = CommonCatalogFixtures.webhookAutoMerge();

        assertThat(GitHubWebhookAutoMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunPullRequestIsCopied() {
        final GitHubWebhookCheckRunPullRequest fixture = CommonCatalogFixtures.webhookCheckRunPullRequest();

        assertThat(GitHubWebhookCheckRunPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunPullRequestBaseIsCopied() {
        final GitHubWebhookCheckRunPullRequestBase fixture = CommonCatalogFixtures.webhookCheckRunPullRequestBase();

        assertThat(GitHubWebhookCheckRunPullRequestBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertDismissalRequestDataIsCopied() {
        final GitHubWebhookCodeScanningAlertDismissalRequestData fixture =
                CommonCatalogFixtures.webhookCodeScanningAlertDismissalRequestData();

        assertThat(GitHubWebhookCodeScanningAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitterIsCopied() {
        final GitHubWebhookCommitter fixture = CommonCatalogFixtures.webhookCommitter();

        assertThat(GitHubWebhookCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyDeletedDefinitionIsCopied() {
        final GitHubWebhookCustomPropertyDeletedDefinition fixture =
                CommonCatalogFixtures.webhookCustomPropertyDeletedDefinition();

        assertThat(GitHubWebhookCustomPropertyDeletedDefinitionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyValueIsCopied() {
        final GitHubWebhookCustomPropertyValue fixture = CommonCatalogFixtures.webhookCustomPropertyValue();

        assertThat(GitHubWebhookCustomPropertyValueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertDismissalRequestDataIsCopied() {
        final GitHubWebhookDependabotAlertDismissalRequestData fixture =
                CommonCatalogFixtures.webhookDependabotAlertDismissalRequestData();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertDismissalRequestDataItemIsCopied() {
        final GitHubWebhookDependabotAlertDismissalRequestDataItem fixture =
                CommonCatalogFixtures.webhookDependabotAlertDismissalRequestDataItem();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertDependencyPackageIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertDependencyPackage fixture =
                CommonCatalogFixtures.webhookDependabotAlertFixedAlertDependencyPackage();

        assertThat(GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier fixture =
                CommonCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentIsCopied() {
        final GitHubWebhookDeployment fixture = CommonCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewApprovedApproverIsCopied() {
        final GitHubWebhookDeploymentReviewApprovedApprover fixture =
                CommonCatalogFixtures.webhookDeploymentReviewApprovedApprover();

        assertThat(GitHubWebhookDeploymentReviewApprovedApproverBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentWorkflowRunHeadRepositoryIsCopied() {
        final GitHubWebhookDeploymentWorkflowRunHeadRepository fixture =
                CommonCatalogFixtures.webhookDeploymentWorkflowRunHeadRepository();

        assertThat(GitHubWebhookDeploymentWorkflowRunHeadRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentWorkflowRunReferencedWorkflowIsCopied() {
        final GitHubWebhookDeploymentWorkflowRunReferencedWorkflow fixture =
                CommonCatalogFixtures.webhookDeploymentWorkflowRunReferencedWorkflow();

        assertThat(GitHubWebhookDeploymentWorkflowRunReferencedWorkflowBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionIsCopied() {
        final GitHubWebhookDiscussion fixture = CommonCatalogFixtures.webhookDiscussion();

        assertThat(GitHubWebhookDiscussionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCategoryIsCopied() {
        final GitHubWebhookDiscussionCategory fixture = CommonCatalogFixtures.webhookDiscussionCategory();

        assertThat(GitHubWebhookDiscussionCategoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEnterpriseIsCopied() {
        final GitHubWebhookEnterprise fixture = CommonCatalogFixtures.webhookEnterprise();

        assertThat(GitHubWebhookEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestIsCopied() {
        final GitHubWebhookExemptionRequest fixture = CommonCatalogFixtures.webhookExemptionRequest();

        assertThat(GitHubWebhookExemptionRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionRequestMetadataIsCopied() {
        final GitHubWebhookExemptionRequestMetadata fixture = CommonCatalogFixtures.webhookExemptionRequestMetadata();

        assertThat(GitHubWebhookExemptionRequestMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookExemptionResponseIsCopied() {
        final GitHubWebhookExemptionResponse fixture = CommonCatalogFixtures.webhookExemptionResponse();

        assertThat(GitHubWebhookExemptionResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookForkRepositoryIsCopied() {
        final GitHubWebhookForkRepository fixture = CommonCatalogFixtures.webhookForkRepository();

        assertThat(GitHubWebhookForkRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFullRepositorySecurityAndAnalysisIsCopied() {
        final GitHubWebhookFullRepositorySecurityAndAnalysis fixture =
                CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysis();

        assertThat(GitHubWebhookFullRepositorySecurityAndAnalysisBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityIsCopied() {
        final GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurity fixture =
                CommonCatalogFixtures.webhookFullRepositorySecurityAndAnalysisAdvancedSecurity();

        assertThat(GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationIsCopied() {
        final GitHubWebhookInstallation fixture = CommonCatalogFixtures.webhookInstallation();

        assertThat(GitHubWebhookInstallationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookInstallationCreatedRepositoryIsCopied() {
        final GitHubWebhookInstallationCreatedRepository fixture =
                CommonCatalogFixtures.webhookInstallationCreatedRepository();

        assertThat(GitHubWebhookInstallationCreatedRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIntegrationIsCopied() {
        final GitHubWebhookIntegration fixture = CommonCatalogFixtures.webhookIntegration();

        assertThat(GitHubWebhookIntegrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIntegrationPermissionsIsCopied() {
        final GitHubWebhookIntegrationPermissions fixture = CommonCatalogFixtures.webhookIntegrationPermissions();

        assertThat(GitHubWebhookIntegrationPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueIsCopied() {
        final GitHubWebhookIssue fixture = CommonCatalogFixtures.webhookIssue();

        assertThat(GitHubWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueAssigneeIsCopied() {
        final GitHubWebhookIssueAssignee fixture = CommonCatalogFixtures.webhookIssueAssignee();

        assertThat(GitHubWebhookIssueAssigneeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentIsCopied() {
        final GitHubWebhookIssueComment fixture = CommonCatalogFixtures.webhookIssueComment();

        assertThat(GitHubWebhookIssueCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentEditedChangesIsCopied() {
        final GitHubWebhookIssueCommentEditedChanges fixture = CommonCatalogFixtures.webhookIssueCommentEditedChanges();

        assertThat(GitHubWebhookIssueCommentEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsIsCopied() {
        final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions fixture =
                CommonCatalogFixtures.webhookIssueCommentEditedIssuePerformedViaGithubAppPermissions();

        assertThat(GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueDependenciesSummaryIsCopied() {
        final GitHubWebhookIssueDependenciesSummary fixture = CommonCatalogFixtures.webhookIssueDependenciesSummary();

        assertThat(GitHubWebhookIssueDependenciesSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueFieldValueIsCopied() {
        final GitHubWebhookIssueFieldValue fixture = CommonCatalogFixtures.webhookIssueFieldValue();

        assertThat(GitHubWebhookIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueFieldValueMultiSelectOptionIsCopied() {
        final GitHubWebhookIssueFieldValueMultiSelectOption fixture =
                CommonCatalogFixtures.webhookIssueFieldValueMultiSelectOption();

        assertThat(GitHubWebhookIssueFieldValueMultiSelectOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueLabelIsCopied() {
        final GitHubWebhookIssueLabel fixture = CommonCatalogFixtures.webhookIssueLabel();

        assertThat(GitHubWebhookIssueLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuePerformedViaGithubApp fixture =
                CommonCatalogFixtures.webhookIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuePullRequestIsCopied() {
        final GitHubWebhookIssuePullRequest fixture = CommonCatalogFixtures.webhookIssuePullRequest();

        assertThat(GitHubWebhookIssuePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueReactionsIsCopied() {
        final GitHubWebhookIssueReactions fixture = CommonCatalogFixtures.webhookIssueReactions();

        assertThat(GitHubWebhookIssueReactionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueStatusIsCopied() {
        final GitHubWebhookIssueStatus fixture = CommonCatalogFixtures.webhookIssueStatus();

        assertThat(GitHubWebhookIssueStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueTypeIsCopied() {
        final GitHubWebhookIssueType fixture = CommonCatalogFixtures.webhookIssueType();

        assertThat(GitHubWebhookIssueTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesEditedChangesIsCopied() {
        final GitHubWebhookIssuesEditedChanges fixture = CommonCatalogFixtures.webhookIssuesEditedChanges();

        assertThat(GitHubWebhookIssuesEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesEditedChangesBodyIsCopied() {
        final GitHubWebhookIssuesEditedChangesBody fixture = CommonCatalogFixtures.webhookIssuesEditedChangesBody();

        assertThat(GitHubWebhookIssuesEditedChangesBodyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesEditedIssueAssigneeIsCopied() {
        final GitHubWebhookIssuesEditedIssueAssignee fixture = CommonCatalogFixtures.webhookIssuesEditedIssueAssignee();

        assertThat(GitHubWebhookIssuesEditedIssueAssigneeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLockedIssuePerformedViaGithubAppPermissionsIsCopied() {
        final GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions fixture =
                CommonCatalogFixtures.webhookIssuesLockedIssuePerformedViaGithubAppPermissions();

        assertThat(GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsIsCopied() {
        final GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissions fixture =
                CommonCatalogFixtures.webhookIssuesReopenedIssuePerformedViaGithubAppPermissions();

        assertThat(GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelIsCopied() {
        final GitHubWebhookLabel fixture = CommonCatalogFixtures.webhookLabel();

        assertThat(GitHubWebhookLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLicenseIsCopied() {
        final GitHubWebhookLicense fixture = CommonCatalogFixtures.webhookLicense();

        assertThat(GitHubWebhookLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLicenseComplianceAlertClosureRequestDataIsCopied() {
        final GitHubWebhookLicenseComplianceAlertClosureRequestData fixture =
                CommonCatalogFixtures.webhookLicenseComplianceAlertClosureRequestData();

        assertThat(GitHubWebhookLicenseComplianceAlertClosureRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLicenseSimpleIsCopied() {
        final GitHubWebhookLicenseSimple fixture = CommonCatalogFixtures.webhookLicenseSimple();

        assertThat(GitHubWebhookLicenseSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLinkIsCopied() {
        final GitHubWebhookLink fixture = CommonCatalogFixtures.webhookLink();

        assertThat(GitHubWebhookLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberEditedChangesPermissionIsCopied() {
        final GitHubWebhookMemberEditedChangesPermission fixture =
                CommonCatalogFixtures.webhookMemberEditedChangesPermission();

        assertThat(GitHubWebhookMemberEditedChangesPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneIsCopied() {
        final GitHubWebhookMilestone fixture = CommonCatalogFixtures.webhookMilestone();

        assertThat(GitHubWebhookMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMinimizedIssueCommentIsCopied() {
        final GitHubWebhookMinimizedIssueComment fixture = CommonCatalogFixtures.webhookMinimizedIssueComment();

        assertThat(GitHubWebhookMinimizedIssueCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationSimpleIsCopied() {
        final GitHubWebhookOrganizationSimple fixture = CommonCatalogFixtures.webhookOrganizationSimple();

        assertThat(GitHubWebhookOrganizationSimpleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackagePublishedPackagePackageVersionPackageFileIsCopied() {
        final GitHubWebhookPackagePublishedPackagePackageVersionPackageFile fixture =
                CommonCatalogFixtures.webhookPackagePublishedPackagePackageVersionPackageFile();

        assertThat(GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageUpdatedPackagePackageVersionDockerMetadataIsCopied() {
        final GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata fixture =
                CommonCatalogFixtures.webhookPackageUpdatedPackagePackageVersionDockerMetadata();

        assertThat(GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageVersionContainerMetadataIsCopied() {
        final GitHubWebhookPackageVersionContainerMetadata fixture =
                CommonCatalogFixtures.webhookPackageVersionContainerMetadata();

        assertThat(GitHubWebhookPackageVersionContainerMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPackageVersionContainerMetadataTagIsCopied() {
        final GitHubWebhookPackageVersionContainerMetadataTag fixture =
                CommonCatalogFixtures.webhookPackageVersionContainerMetadataTag();

        assertThat(GitHubWebhookPackageVersionContainerMetadataTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPinnedIssueCommentIsCopied() {
        final GitHubWebhookPinnedIssueComment fixture = CommonCatalogFixtures.webhookPinnedIssueComment();

        assertThat(GitHubWebhookPinnedIssueCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCardEditedChangesNoteIsCopied() {
        final GitHubWebhookProjectCardEditedChangesNote fixture =
                CommonCatalogFixtures.webhookProjectCardEditedChangesNote();

        assertThat(GitHubWebhookProjectCardEditedChangesNoteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2StatusUpdateIsCopied() {
        final GitHubWebhookProjectsV2StatusUpdate fixture = CommonCatalogFixtures.webhookProjectsV2StatusUpdate();

        assertThat(GitHubWebhookProjectsV2StatusUpdateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestAutoMergeIsCopied() {
        final GitHubWebhookPullRequestAutoMerge fixture = CommonCatalogFixtures.webhookPullRequestAutoMerge();

        assertThat(GitHubWebhookPullRequestAutoMergeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestBaseIsCopied() {
        final GitHubWebhookPullRequestBase fixture = CommonCatalogFixtures.webhookPullRequestBase();

        assertThat(GitHubWebhookPullRequestBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLabelIsCopied() {
        final GitHubWebhookPullRequestLabel fixture = CommonCatalogFixtures.webhookPullRequestLabel();

        assertThat(GitHubWebhookPullRequestLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLabeledLabelIsCopied() {
        final GitHubWebhookPullRequestLabeledLabel fixture = CommonCatalogFixtures.webhookPullRequestLabeledLabel();

        assertThat(GitHubWebhookPullRequestLabeledLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLinksIsCopied() {
        final GitHubWebhookPullRequestLinks fixture = CommonCatalogFixtures.webhookPullRequestLinks();

        assertThat(GitHubWebhookPullRequestLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestLockedPullRequestRequestedReviewersTeamIsCopied() {
        final GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam fixture =
                CommonCatalogFixtures.webhookPullRequestLockedPullRequestRequestedReviewersTeam();

        assertThat(GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestMilestoneIsCopied() {
        final GitHubWebhookPullRequestMilestone fixture = CommonCatalogFixtures.webhookPullRequestMilestone();

        assertThat(GitHubWebhookPullRequestMilestoneBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamIsCopied() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam fixture =
                CommonCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentLinksIsCopied() {
        final GitHubWebhookPullRequestReviewCommentLinks fixture =
                CommonCatalogFixtures.webhookPullRequestReviewCommentLinks();

        assertThat(GitHubWebhookPullRequestReviewCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestStackIsCopied() {
        final GitHubWebhookPullRequestStack fixture = CommonCatalogFixtures.webhookPullRequestStack();

        assertThat(GitHubWebhookPullRequestStackBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestStackBaseIsCopied() {
        final GitHubWebhookPullRequestStackBase fixture = CommonCatalogFixtures.webhookPullRequestStackBase();

        assertThat(GitHubWebhookPullRequestStackBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPushRulesetBypassExemptionRequestDataIsCopied() {
        final GitHubWebhookPushRulesetBypassExemptionRequestData fixture =
                CommonCatalogFixtures.webhookPushRulesetBypassExemptionRequestData();

        assertThat(GitHubWebhookPushRulesetBypassExemptionRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPushRulesetBypassExemptionRequestDataItemIsCopied() {
        final GitHubWebhookPushRulesetBypassExemptionRequestDataItem fixture =
                CommonCatalogFixtures.webhookPushRulesetBypassExemptionRequestDataItem();

        assertThat(GitHubWebhookPushRulesetBypassExemptionRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReactionsIsCopied() {
        final GitHubWebhookReactions fixture = CommonCatalogFixtures.webhookReactions();

        assertThat(GitHubWebhookReactionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoRefIsCopied() {
        final GitHubWebhookRepoRef fixture = CommonCatalogFixtures.webhookRepoRef();

        assertThat(GitHubWebhookRepoRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitHubWebhookRepository fixture = CommonCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryCodeSearchIndexStatusIsCopied() {
        final GitHubWebhookRepositoryCodeSearchIndexStatus fixture =
                CommonCatalogFixtures.webhookRepositoryCodeSearchIndexStatus();

        assertThat(GitHubWebhookRepositoryCodeSearchIndexStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryEditedChangesTopicsIsCopied() {
        final GitHubWebhookRepositoryEditedChangesTopics fixture =
                CommonCatalogFixtures.webhookRepositoryEditedChangesTopics();

        assertThat(GitHubWebhookRepositoryEditedChangesTopicsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryPermissionsIsCopied() {
        final GitHubWebhookRepositoryPermissions fixture = CommonCatalogFixtures.webhookRepositoryPermissions();

        assertThat(GitHubWebhookRepositoryPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTemplateRepositoryIsCopied() {
        final GitHubWebhookRepositoryTemplateRepository fixture =
                CommonCatalogFixtures.webhookRepositoryTemplateRepository();

        assertThat(GitHubWebhookRepositoryTemplateRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTemplateRepositoryOwnerIsCopied() {
        final GitHubWebhookRepositoryTemplateRepositoryOwner fixture =
                CommonCatalogFixtures.webhookRepositoryTemplateRepositoryOwner();

        assertThat(GitHubWebhookRepositoryTemplateRepositoryOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryTemplateRepositoryPermissionsIsCopied() {
        final GitHubWebhookRepositoryTemplateRepositoryPermissions fixture =
                CommonCatalogFixtures.webhookRepositoryTemplateRepositoryPermissions();

        assertThat(GitHubWebhookRepositoryTemplateRepositoryPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReviewCommentIsCopied() {
        final GitHubWebhookReviewComment fixture = CommonCatalogFixtures.webhookReviewComment();

        assertThat(GitHubWebhookReviewCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRubyGemsMetadataIsCopied() {
        final GitHubWebhookRubyGemsMetadata fixture = CommonCatalogFixtures.webhookRubyGemsMetadata();

        assertThat(GitHubWebhookRubyGemsMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRubyGemsMetadataVersionInfoIsCopied() {
        final GitHubWebhookRubyGemsMetadataVersionInfo fixture =
                CommonCatalogFixtures.webhookRubyGemsMetadataVersionInfo();

        assertThat(GitHubWebhookRubyGemsMetadataVersionInfoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertCreatedAlertIsCopied() {
        final GitHubWebhookSecretScanningAlertCreatedAlert fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert();

        assertThat(GitHubWebhookSecretScanningAlertCreatedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertCreatedAlertMetadataIsCopied() {
        final GitHubWebhookSecretScanningAlertCreatedAlertMetadata fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlertMetadata();

        assertThat(GitHubWebhookSecretScanningAlertCreatedAlertMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertDismissalRequestDataIsCopied() {
        final GitHubWebhookSecretScanningAlertDismissalRequestData fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertDismissalRequestData();

        assertThat(GitHubWebhookSecretScanningAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningAlertDismissalRequestDataItemIsCopied() {
        final GitHubWebhookSecretScanningAlertDismissalRequestDataItem fixture =
                CommonCatalogFixtures.webhookSecretScanningAlertDismissalRequestDataItem();

        assertThat(GitHubWebhookSecretScanningAlertDismissalRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningPushProtectionExemptionRequestDataIsCopied() {
        final GitHubWebhookSecretScanningPushProtectionExemptionRequestData fixture =
                CommonCatalogFixtures.webhookSecretScanningPushProtectionExemptionRequestData();

        assertThat(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningPushProtectionExemptionRequestDataItemIsCopied() {
        final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItem fixture =
                CommonCatalogFixtures.webhookSecretScanningPushProtectionExemptionRequestDataItem();

        assertThat(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationIsCopied() {
        final GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocation fixture =
                CommonCatalogFixtures.webhookSecretScanningPushProtectionExemptionRequestDataItemLocation();

        assertThat(GitHubWebhookSecretScanningPushProtectionExemptionRequestDataItemLocationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3IsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3 fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeveritiesCvssV3Builder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference fixture =
                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsIsCopied() {
        final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions fixture =
                CommonCatalogFixtures.webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptions();

        assertThat(GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerIsCopied() {
        final GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer fixture =
                CommonCatalogFixtures.webhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewer();

        assertThat(GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimpleCommitIsCopied() {
        final GitHubWebhookSimpleCommit fixture = CommonCatalogFixtures.webhookSimpleCommit();

        assertThat(GitHubWebhookSimpleCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimpleInstallationIsCopied() {
        final GitHubWebhookSimpleInstallation fixture = CommonCatalogFixtures.webhookSimpleInstallation();

        assertThat(GitHubWebhookSimpleInstallationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestRequestedReviewersTeamIsCopied() {
        final GitHubWebhookSimplePullRequestRequestedReviewersTeam fixture =
                CommonCatalogFixtures.webhookSimplePullRequestRequestedReviewersTeam();

        assertThat(GitHubWebhookSimplePullRequestRequestedReviewersTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimpleUserIsCopied() {
        final GitHubWebhookSimpleUser fixture = CommonCatalogFixtures.webhookSimpleUser();

        assertThat(GitHubWebhookSimpleUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubIssuesSummaryIsCopied() {
        final GitHubWebhookSubIssuesSummary fixture = CommonCatalogFixtures.webhookSubIssuesSummary();

        assertThat(GitHubWebhookSubIssuesSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamIsCopied() {
        final GitHubWebhookTeam fixture = CommonCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamParentIsCopied() {
        final GitHubWebhookTeamParent fixture = CommonCatalogFixtures.webhookTeamParent();

        assertThat(GitHubWebhookTeamParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamSimpleIsCopied() {
        final GitHubWebhookTeamSimple fixture = CommonCatalogFixtures.webhookTeamSimple();

        assertThat(GitHubWebhookTeamSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserIsCopied() {
        final GitHubWebhookUser fixture = CommonCatalogFixtures.webhookUser();

        assertThat(GitHubWebhookUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserWithoutViewTypeIsCopied() {
        final GitHubWebhookUserWithoutViewType fixture = CommonCatalogFixtures.webhookUserWithoutViewType();

        assertThat(GitHubWebhookUserWithoutViewTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowIsCopied() {
        final GitHubWebhookWorkflow fixture = CommonCatalogFixtures.webhookWorkflow();

        assertThat(GitHubWebhookWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
