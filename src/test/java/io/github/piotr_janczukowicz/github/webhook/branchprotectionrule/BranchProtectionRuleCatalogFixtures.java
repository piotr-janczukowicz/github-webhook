package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class BranchProtectionRuleCatalogFixtures {

    private BranchProtectionRuleCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookBranchProtectionRule webhookBranchProtectionRule() {
        return GitHubWebhookBranchProtectionRuleBuilder.builder()
                .adminEnforced(true)
                .allowDeletionsEnforcementLevel(GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .allowForcePushesEnforcementLevel(GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .authorizedActorNames(List.of("authorized_actor_name"))
                .authorizedActorsOnly(true)
                .authorizedDismissalActorsOnly(true)
                .createProtected(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissStaleReviewsOnPush(true)
                .id(3_000_000_000L)
                .ignoreApprovalsFromContributors(true)
                .linearHistoryRequirementEnforcementLevel(
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .lockBranchEnforcementLevel(GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .lockAllowsForkSync(true)
                .mergeQueueEnforcementLevel(GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .name("name")
                .pullRequestReviewsEnforcementLevel(GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .repositoryId(3_000_000_000L)
                .requireCodeOwnerReview(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredConversationResolutionLevel(
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .requiredDeploymentsEnforcementLevel(
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .requiredStatusChecks(List.of("required_status_check"))
                .requiredStatusChecksEnforcementLevel(
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .signatureRequirementEnforcementLevel(
                        GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .strictRequiredStatusChecksPolicy(true)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookBranchProtectionRuleCreatedEvent webhookBranchProtectionRuleCreatedEvent() {
        return GitHubWebhookBranchProtectionRuleCreatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .rule(webhookBranchProtectionRule())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookBranchProtectionRuleDeletedEvent webhookBranchProtectionRuleDeletedEvent() {
        return GitHubWebhookBranchProtectionRuleDeletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .rule(webhookBranchProtectionRule())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookBranchProtectionRuleEditedChanges webhookBranchProtectionRuleEditedChanges() {
        return GitHubWebhookBranchProtectionRuleEditedChangesBuilder.builder()
                .adminEnforced(webhookBranchProtectionRuleEditedChangesAdminEnforced())
                .authorizedActorNames(webhookBranchProtectionRuleEditedChangesAuthorizedActorNames())
                .authorizedActorsOnly(webhookBranchProtectionRuleEditedChangesAdminEnforced())
                .authorizedDismissalActorsOnly(webhookBranchProtectionRuleEditedChangesAdminEnforced())
                .linearHistoryRequirementEnforcementLevel(
                        webhookEditedChangesLinearHistoryRequirementEnforcementLevel())
                .lockBranchEnforcementLevel(webhookEditedChangesLinearHistoryRequirementEnforcementLevel())
                .lockAllowsForkSync(webhookBranchProtectionRuleEditedChangesAdminEnforced())
                .pullRequestReviewsEnforcementLevel(webhookEditedChangesLinearHistoryRequirementEnforcementLevel())
                .requireLastPushApproval(webhookBranchProtectionRuleEditedChangesAdminEnforced())
                .requiredStatusChecks(webhookBranchProtectionRuleEditedChangesAuthorizedActorNames())
                .requiredStatusChecksEnforcementLevel(webhookEditedChangesLinearHistoryRequirementEnforcementLevel())
                .build();
    }

    static GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced
            webhookBranchProtectionRuleEditedChangesAdminEnforced() {
        return GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder.builder()
                .from(true)
                .build();
    }

    static GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames
            webhookBranchProtectionRuleEditedChangesAuthorizedActorNames() {
        return GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder.builder()
                .from(List.of("from"))
                .build();
    }

    static GitHubWebhookBranchProtectionRuleEditedEvent webhookBranchProtectionRuleEditedEvent() {
        return GitHubWebhookBranchProtectionRuleEditedEventBuilder.builder()
                .changes(webhookBranchProtectionRuleEditedChanges())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .rule(webhookBranchProtectionRule())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel
            webhookEditedChangesLinearHistoryRequirementEnforcementLevel() {
        return GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder.builder()
                .from(GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.OFF)
                .build();
    }
}
