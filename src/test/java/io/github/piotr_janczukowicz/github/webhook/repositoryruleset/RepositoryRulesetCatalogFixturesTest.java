package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryRulesetCatalogFixturesTest {

    @Test
    void webhookActor_shouldEqualItsBuilderCopy() {
        final GitHubWebhookActor fixture = RepositoryRulesetCatalogFixtures.webhookActor();

        assertThat(GitHubWebhookActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookBranchNamePattern_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchNamePattern fixture = RepositoryRulesetCatalogFixtures.webhookBranchNamePattern();

        assertThat(GitHubWebhookBranchNamePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeCoverage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeCoverage fixture = RepositoryRulesetCatalogFixtures.webhookCodeCoverage();

        assertThat(GitHubWebhookCodeCoverageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCodeCoverageParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeCoverageParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCodeCoverageParameters();

        assertThat(GitHubWebhookCodeCoverageParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeQuality_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeQuality fixture = RepositoryRulesetCatalogFixtures.webhookCodeQuality();

        assertThat(GitHubWebhookCodeQualityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCodeQualityParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeQualityParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCodeQualityParameters();

        assertThat(GitHubWebhookCodeQualityParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanning_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanning fixture = RepositoryRulesetCatalogFixtures.webhookCodeScanning();

        assertThat(GitHubWebhookCodeScanningBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCodeScanningParameters();

        assertThat(GitHubWebhookCodeScanningParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningTool_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningTool fixture = RepositoryRulesetCatalogFixtures.webhookCodeScanningTool();

        assertThat(GitHubWebhookCodeScanningToolBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCommitAuthorEmailPattern_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCommitAuthorEmailPattern fixture =
                RepositoryRulesetCatalogFixtures.webhookCommitAuthorEmailPattern();

        assertThat(GitHubWebhookCommitAuthorEmailPatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCommitMessagePattern_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCommitMessagePattern fixture =
                RepositoryRulesetCatalogFixtures.webhookCommitMessagePattern();

        assertThat(GitHubWebhookCommitMessagePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCommitterEmailPattern_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCommitterEmailPattern fixture =
                RepositoryRulesetCatalogFixtures.webhookCommitterEmailPattern();

        assertThat(GitHubWebhookCommitterEmailPatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCopilotCodeReview_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCopilotCodeReview fixture = RepositoryRulesetCatalogFixtures.webhookCopilotCodeReview();

        assertThat(GitHubWebhookCopilotCodeReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCopilotCodeReviewParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCopilotCodeReviewParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCopilotCodeReviewParameters();

        assertThat(GitHubWebhookCopilotCodeReviewParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCreation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCreation fixture = RepositoryRulesetCatalogFixtures.webhookCreation();

        assertThat(GitHubWebhookCreationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeletion_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeletion fixture = RepositoryRulesetCatalogFixtures.webhookDeletion();

        assertThat(GitHubWebhookDeletionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDismissalRestriction_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDismissalRestriction fixture =
                RepositoryRulesetCatalogFixtures.webhookDismissalRestriction();

        assertThat(GitHubWebhookDismissalRestrictionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookFileExtensionRestriction_shouldEqualItsBuilderCopy() {
        final GitHubWebhookFileExtensionRestriction fixture =
                RepositoryRulesetCatalogFixtures.webhookFileExtensionRestriction();

        assertThat(GitHubWebhookFileExtensionRestrictionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookFileExtensionRestrictionParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookFileExtensionRestrictionParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookFileExtensionRestrictionParameters();

        assertThat(GitHubWebhookFileExtensionRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookFilePathRestriction_shouldEqualItsBuilderCopy() {
        final GitHubWebhookFilePathRestriction fixture = RepositoryRulesetCatalogFixtures.webhookFilePathRestriction();

        assertThat(GitHubWebhookFilePathRestrictionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookFilePathRestrictionParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookFilePathRestrictionParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookFilePathRestrictionParameters();

        assertThat(GitHubWebhookFilePathRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLicenseComplianceScanning_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLicenseComplianceScanning fixture =
                RepositoryRulesetCatalogFixtures.webhookLicenseComplianceScanning();

        assertThat(GitHubWebhookLicenseComplianceScanningBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMaxFilePathLength_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMaxFilePathLength fixture = RepositoryRulesetCatalogFixtures.webhookMaxFilePathLength();

        assertThat(GitHubWebhookMaxFilePathLengthBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMaxFilePathLengthParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMaxFilePathLengthParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookMaxFilePathLengthParameters();

        assertThat(GitHubWebhookMaxFilePathLengthParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMaxFileSize_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMaxFileSize fixture = RepositoryRulesetCatalogFixtures.webhookMaxFileSize();

        assertThat(GitHubWebhookMaxFileSizeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMaxFileSizeParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMaxFileSizeParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookMaxFileSizeParameters();

        assertThat(GitHubWebhookMaxFileSizeParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMergeQueue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMergeQueue fixture = RepositoryRulesetCatalogFixtures.webhookMergeQueue();

        assertThat(GitHubWebhookMergeQueueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMergeQueueParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMergeQueueParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookMergeQueueParameters();

        assertThat(GitHubWebhookMergeQueueParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookNonFastForward_shouldEqualItsBuilderCopy() {
        final GitHubWebhookNonFastForward fixture = RepositoryRulesetCatalogFixtures.webhookNonFastForward();

        assertThat(GitHubWebhookNonFastForwardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRulesetConditions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRulesetConditions fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditions();

        assertThat(GitHubWebhookOrganizationRulesetConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRulesetConditionsRefName_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRulesetConditionsRefName fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRefName();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRefNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRulesetConditionsRepositoryId_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRulesetConditionsRepositoryId fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRepositoryId();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRulesetConditionsRepositoryName_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRulesetConditionsRepositoryName fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRepositoryName();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRulesetConditionsRepositoryProperty_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRulesetConditionsRepositoryProperty fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRepositoryProperty();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequest fixture = RepositoryRulesetCatalogFixtures.webhookPullRequest();

        assertThat(GitHubWebhookPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookPullRequestParameters();

        assertThat(GitHubWebhookPullRequestParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRuleset_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRuleset fixture = RepositoryRulesetCatalogFixtures.webhookRepositoryRuleset();

        assertThat(GitHubWebhookRepositoryRulesetBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetBypassActor_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetBypassActor fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetBypassActor();

        assertThat(GitHubWebhookRepositoryRulesetBypassActorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetConditionsForRefNames_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetConditionsForRefNames fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetConditionsForRefNames();

        assertThat(GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetCreatedEvent fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetCreatedEvent();

        assertThat(GitHubWebhookRepositoryRulesetCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetDeletedEvent fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetDeletedEvent();

        assertThat(GitHubWebhookRepositoryRulesetDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChanges fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChanges();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChangesConditions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChangesConditions fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesConditions();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChangesConditionsUpdated_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesConditionsUpdated();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChangesConditionsUpdatedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesConditionsUpdatedChanges();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChangesRules_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChangesRules fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesRules();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChangesRulesUpdated_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesRulesUpdated();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedChangesRulesUpdatedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesRulesUpdatedChanges();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetEditedEvent fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedEvent();

        assertThat(GitHubWebhookRepositoryRulesetEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetLinks_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetLinks fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetLinks();

        assertThat(GitHubWebhookRepositoryRulesetLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetLinksHtml_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetLinksHtml fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetLinksHtml();

        assertThat(GitHubWebhookRepositoryRulesetLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryRulesetPropertyTargetingDefinition_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryRulesetPropertyTargetingDefinition fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetPropertyTargetingDefinition();

        assertThat(GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredDeployments_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredDeployments fixture = RepositoryRulesetCatalogFixtures.webhookRequiredDeployments();

        assertThat(GitHubWebhookRequiredDeploymentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredDeploymentsParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredDeploymentsParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredDeploymentsParameters();

        assertThat(GitHubWebhookRequiredDeploymentsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredLinearHistory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredLinearHistory fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredLinearHistory();

        assertThat(GitHubWebhookRequiredLinearHistoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredReviewerConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredReviewerConfiguration fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredReviewerConfiguration();

        assertThat(GitHubWebhookRequiredReviewerConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredSignatures_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredSignatures fixture = RepositoryRulesetCatalogFixtures.webhookRequiredSignatures();

        assertThat(GitHubWebhookRequiredSignaturesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredStatusChecks_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredStatusChecks fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredStatusChecks();

        assertThat(GitHubWebhookRequiredStatusChecksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRequiredStatusChecksParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRequiredStatusChecksParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredStatusChecksParameters();

        assertThat(GitHubWebhookRequiredStatusChecksParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReviewer_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReviewer fixture = RepositoryRulesetCatalogFixtures.webhookReviewer();

        assertThat(GitHubWebhookReviewerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookStatusCheckConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusCheckConfiguration fixture =
                RepositoryRulesetCatalogFixtures.webhookStatusCheckConfiguration();

        assertThat(GitHubWebhookStatusCheckConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTagNamePattern_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTagNamePattern fixture = RepositoryRulesetCatalogFixtures.webhookTagNamePattern();

        assertThat(GitHubWebhookTagNamePatternBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTagNamePatternParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTagNamePatternParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookTagNamePatternParameters();

        assertThat(GitHubWebhookTagNamePatternParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookUpdate_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUpdate fixture = RepositoryRulesetCatalogFixtures.webhookUpdate();

        assertThat(GitHubWebhookUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookUpdateParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUpdateParameters fixture = RepositoryRulesetCatalogFixtures.webhookUpdateParameters();

        assertThat(GitHubWebhookUpdateParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowFileReference_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowFileReference fixture =
                RepositoryRulesetCatalogFixtures.webhookWorkflowFileReference();

        assertThat(GitHubWebhookWorkflowFileReferenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflows_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflows fixture = RepositoryRulesetCatalogFixtures.webhookWorkflows();

        assertThat(GitHubWebhookWorkflowsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowsParameters_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowsParameters fixture = RepositoryRulesetCatalogFixtures.webhookWorkflowsParameters();

        assertThat(GitHubWebhookWorkflowsParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
