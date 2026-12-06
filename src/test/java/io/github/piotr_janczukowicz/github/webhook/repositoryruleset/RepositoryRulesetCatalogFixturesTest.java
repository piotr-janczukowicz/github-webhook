package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryRulesetCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookActorIsCopied() {
        final GitHubWebhookActor fixture = RepositoryRulesetCatalogFixtures.webhookActor();

        assertThat(GitHubWebhookActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchNamePatternIsCopied() {
        final GitHubWebhookBranchNamePattern fixture = RepositoryRulesetCatalogFixtures.webhookBranchNamePattern();

        assertThat(GitHubWebhookBranchNamePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeCoverageIsCopied() {
        final GitHubWebhookCodeCoverage fixture = RepositoryRulesetCatalogFixtures.webhookCodeCoverage();

        assertThat(GitHubWebhookCodeCoverageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeCoverageParametersIsCopied() {
        final GitHubWebhookCodeCoverageParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCodeCoverageParameters();

        assertThat(GitHubWebhookCodeCoverageParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeQualityIsCopied() {
        final GitHubWebhookCodeQuality fixture = RepositoryRulesetCatalogFixtures.webhookCodeQuality();

        assertThat(GitHubWebhookCodeQualityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeQualityParametersIsCopied() {
        final GitHubWebhookCodeQualityParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCodeQualityParameters();

        assertThat(GitHubWebhookCodeQualityParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningIsCopied() {
        final GitHubWebhookCodeScanning fixture = RepositoryRulesetCatalogFixtures.webhookCodeScanning();

        assertThat(GitHubWebhookCodeScanningBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningParametersIsCopied() {
        final GitHubWebhookCodeScanningParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCodeScanningParameters();

        assertThat(GitHubWebhookCodeScanningParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningToolIsCopied() {
        final GitHubWebhookCodeScanningTool fixture = RepositoryRulesetCatalogFixtures.webhookCodeScanningTool();

        assertThat(GitHubWebhookCodeScanningToolBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitAuthorEmailPatternIsCopied() {
        final GitHubWebhookCommitAuthorEmailPattern fixture =
                RepositoryRulesetCatalogFixtures.webhookCommitAuthorEmailPattern();

        assertThat(GitHubWebhookCommitAuthorEmailPatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitMessagePatternIsCopied() {
        final GitHubWebhookCommitMessagePattern fixture =
                RepositoryRulesetCatalogFixtures.webhookCommitMessagePattern();

        assertThat(GitHubWebhookCommitMessagePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitterEmailPatternIsCopied() {
        final GitHubWebhookCommitterEmailPattern fixture =
                RepositoryRulesetCatalogFixtures.webhookCommitterEmailPattern();

        assertThat(GitHubWebhookCommitterEmailPatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCopilotCodeReviewIsCopied() {
        final GitHubWebhookCopilotCodeReview fixture = RepositoryRulesetCatalogFixtures.webhookCopilotCodeReview();

        assertThat(GitHubWebhookCopilotCodeReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCopilotCodeReviewParametersIsCopied() {
        final GitHubWebhookCopilotCodeReviewParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookCopilotCodeReviewParameters();

        assertThat(GitHubWebhookCopilotCodeReviewParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCreationIsCopied() {
        final GitHubWebhookCreation fixture = RepositoryRulesetCatalogFixtures.webhookCreation();

        assertThat(GitHubWebhookCreationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeletionIsCopied() {
        final GitHubWebhookDeletion fixture = RepositoryRulesetCatalogFixtures.webhookDeletion();

        assertThat(GitHubWebhookDeletionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDismissalRestrictionIsCopied() {
        final GitHubWebhookDismissalRestriction fixture =
                RepositoryRulesetCatalogFixtures.webhookDismissalRestriction();

        assertThat(GitHubWebhookDismissalRestrictionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFileExtensionRestrictionIsCopied() {
        final GitHubWebhookFileExtensionRestriction fixture =
                RepositoryRulesetCatalogFixtures.webhookFileExtensionRestriction();

        assertThat(GitHubWebhookFileExtensionRestrictionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFileExtensionRestrictionParametersIsCopied() {
        final GitHubWebhookFileExtensionRestrictionParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookFileExtensionRestrictionParameters();

        assertThat(GitHubWebhookFileExtensionRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFilePathRestrictionIsCopied() {
        final GitHubWebhookFilePathRestriction fixture = RepositoryRulesetCatalogFixtures.webhookFilePathRestriction();

        assertThat(GitHubWebhookFilePathRestrictionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFilePathRestrictionParametersIsCopied() {
        final GitHubWebhookFilePathRestrictionParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookFilePathRestrictionParameters();

        assertThat(GitHubWebhookFilePathRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLicenseComplianceScanningIsCopied() {
        final GitHubWebhookLicenseComplianceScanning fixture =
                RepositoryRulesetCatalogFixtures.webhookLicenseComplianceScanning();

        assertThat(GitHubWebhookLicenseComplianceScanningBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMaxFilePathLengthIsCopied() {
        final GitHubWebhookMaxFilePathLength fixture = RepositoryRulesetCatalogFixtures.webhookMaxFilePathLength();

        assertThat(GitHubWebhookMaxFilePathLengthBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMaxFilePathLengthParametersIsCopied() {
        final GitHubWebhookMaxFilePathLengthParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookMaxFilePathLengthParameters();

        assertThat(GitHubWebhookMaxFilePathLengthParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMaxFileSizeIsCopied() {
        final GitHubWebhookMaxFileSize fixture = RepositoryRulesetCatalogFixtures.webhookMaxFileSize();

        assertThat(GitHubWebhookMaxFileSizeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMaxFileSizeParametersIsCopied() {
        final GitHubWebhookMaxFileSizeParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookMaxFileSizeParameters();

        assertThat(GitHubWebhookMaxFileSizeParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeQueueIsCopied() {
        final GitHubWebhookMergeQueue fixture = RepositoryRulesetCatalogFixtures.webhookMergeQueue();

        assertThat(GitHubWebhookMergeQueueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeQueueParametersIsCopied() {
        final GitHubWebhookMergeQueueParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookMergeQueueParameters();

        assertThat(GitHubWebhookMergeQueueParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNonFastForwardIsCopied() {
        final GitHubWebhookNonFastForward fixture = RepositoryRulesetCatalogFixtures.webhookNonFastForward();

        assertThat(GitHubWebhookNonFastForwardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRulesetConditionsIsCopied() {
        final GitHubWebhookOrganizationRulesetConditions fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditions();

        assertThat(GitHubWebhookOrganizationRulesetConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRulesetConditionsRefNameIsCopied() {
        final GitHubWebhookOrganizationRulesetConditionsRefName fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRefName();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRefNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRulesetConditionsRepositoryIdIsCopied() {
        final GitHubWebhookOrganizationRulesetConditionsRepositoryId fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRepositoryId();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRulesetConditionsRepositoryNameIsCopied() {
        final GitHubWebhookOrganizationRulesetConditionsRepositoryName fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRepositoryName();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRulesetConditionsRepositoryPropertyIsCopied() {
        final GitHubWebhookOrganizationRulesetConditionsRepositoryProperty fixture =
                RepositoryRulesetCatalogFixtures.webhookOrganizationRulesetConditionsRepositoryProperty();

        assertThat(GitHubWebhookOrganizationRulesetConditionsRepositoryPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestIsCopied() {
        final GitHubWebhookPullRequest fixture = RepositoryRulesetCatalogFixtures.webhookPullRequest();

        assertThat(GitHubWebhookPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestParametersIsCopied() {
        final GitHubWebhookPullRequestParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookPullRequestParameters();

        assertThat(GitHubWebhookPullRequestParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetIsCopied() {
        final GitHubWebhookRepositoryRuleset fixture = RepositoryRulesetCatalogFixtures.webhookRepositoryRuleset();

        assertThat(GitHubWebhookRepositoryRulesetBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetBypassActorIsCopied() {
        final GitHubWebhookRepositoryRulesetBypassActor fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetBypassActor();

        assertThat(GitHubWebhookRepositoryRulesetBypassActorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetConditionsForRefNamesIsCopied() {
        final GitHubWebhookRepositoryRulesetConditionsForRefNames fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetConditionsForRefNames();

        assertThat(GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetCreatedEventIsCopied() {
        final GitHubWebhookRepositoryRulesetCreatedEvent fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetCreatedEvent();

        assertThat(GitHubWebhookRepositoryRulesetCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetDeletedEventIsCopied() {
        final GitHubWebhookRepositoryRulesetDeletedEvent fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetDeletedEvent();

        assertThat(GitHubWebhookRepositoryRulesetDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChanges fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChanges();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesConditionsIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChangesConditions fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesConditions();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesConditionsUpdatedIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesConditionsUpdated();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesConditionsUpdatedChanges();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesRulesIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChangesRules fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesRules();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesRulesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesRulesUpdatedIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesRulesUpdated();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedChangesRulesUpdatedChanges();

        assertThat(GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetEditedEventIsCopied() {
        final GitHubWebhookRepositoryRulesetEditedEvent fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetEditedEvent();

        assertThat(GitHubWebhookRepositoryRulesetEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetLinksIsCopied() {
        final GitHubWebhookRepositoryRulesetLinks fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetLinks();

        assertThat(GitHubWebhookRepositoryRulesetLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetLinksHtmlIsCopied() {
        final GitHubWebhookRepositoryRulesetLinksHtml fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetLinksHtml();

        assertThat(GitHubWebhookRepositoryRulesetLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryRulesetPropertyTargetingDefinitionIsCopied() {
        final GitHubWebhookRepositoryRulesetPropertyTargetingDefinition fixture =
                RepositoryRulesetCatalogFixtures.webhookRepositoryRulesetPropertyTargetingDefinition();

        assertThat(GitHubWebhookRepositoryRulesetPropertyTargetingDefinitionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredDeploymentsIsCopied() {
        final GitHubWebhookRequiredDeployments fixture = RepositoryRulesetCatalogFixtures.webhookRequiredDeployments();

        assertThat(GitHubWebhookRequiredDeploymentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredDeploymentsParametersIsCopied() {
        final GitHubWebhookRequiredDeploymentsParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredDeploymentsParameters();

        assertThat(GitHubWebhookRequiredDeploymentsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredLinearHistoryIsCopied() {
        final GitHubWebhookRequiredLinearHistory fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredLinearHistory();

        assertThat(GitHubWebhookRequiredLinearHistoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredReviewerConfigurationIsCopied() {
        final GitHubWebhookRequiredReviewerConfiguration fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredReviewerConfiguration();

        assertThat(GitHubWebhookRequiredReviewerConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredSignaturesIsCopied() {
        final GitHubWebhookRequiredSignatures fixture = RepositoryRulesetCatalogFixtures.webhookRequiredSignatures();

        assertThat(GitHubWebhookRequiredSignaturesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredStatusChecksIsCopied() {
        final GitHubWebhookRequiredStatusChecks fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredStatusChecks();

        assertThat(GitHubWebhookRequiredStatusChecksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRequiredStatusChecksParametersIsCopied() {
        final GitHubWebhookRequiredStatusChecksParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookRequiredStatusChecksParameters();

        assertThat(GitHubWebhookRequiredStatusChecksParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReviewerIsCopied() {
        final GitHubWebhookReviewer fixture = RepositoryRulesetCatalogFixtures.webhookReviewer();

        assertThat(GitHubWebhookReviewerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusCheckConfigurationIsCopied() {
        final GitHubWebhookStatusCheckConfiguration fixture =
                RepositoryRulesetCatalogFixtures.webhookStatusCheckConfiguration();

        assertThat(GitHubWebhookStatusCheckConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTagNamePatternIsCopied() {
        final GitHubWebhookTagNamePattern fixture = RepositoryRulesetCatalogFixtures.webhookTagNamePattern();

        assertThat(GitHubWebhookTagNamePatternBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTagNamePatternParametersIsCopied() {
        final GitHubWebhookTagNamePatternParameters fixture =
                RepositoryRulesetCatalogFixtures.webhookTagNamePatternParameters();

        assertThat(GitHubWebhookTagNamePatternParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUpdateIsCopied() {
        final GitHubWebhookUpdate fixture = RepositoryRulesetCatalogFixtures.webhookUpdate();

        assertThat(GitHubWebhookUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUpdateParametersIsCopied() {
        final GitHubWebhookUpdateParameters fixture = RepositoryRulesetCatalogFixtures.webhookUpdateParameters();

        assertThat(GitHubWebhookUpdateParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowFileReferenceIsCopied() {
        final GitHubWebhookWorkflowFileReference fixture =
                RepositoryRulesetCatalogFixtures.webhookWorkflowFileReference();

        assertThat(GitHubWebhookWorkflowFileReferenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowsIsCopied() {
        final GitHubWebhookWorkflows fixture = RepositoryRulesetCatalogFixtures.webhookWorkflows();

        assertThat(GitHubWebhookWorkflowsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowsParametersIsCopied() {
        final GitHubWebhookWorkflowsParameters fixture = RepositoryRulesetCatalogFixtures.webhookWorkflowsParameters();

        assertThat(GitHubWebhookWorkflowsParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
