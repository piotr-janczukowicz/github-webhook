package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchProtectionRuleCatalogFixturesTest {

    @Test
    void webhookBranchProtectionRule_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRule fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRule();

        assertThat(GitHubWebhookBranchProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionRuleCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRuleCreatedEvent fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleCreatedEvent();

        assertThat(GitHubWebhookBranchProtectionRuleCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionRuleDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRuleDeletedEvent fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleDeletedEvent();

        assertThat(GitHubWebhookBranchProtectionRuleDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionRuleEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRuleEditedChanges fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedChanges();

        assertThat(GitHubWebhookBranchProtectionRuleEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionRuleEditedChangesAdminEnforced_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedChangesAdminEnforced();

        assertThat(GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionRuleEditedChangesAuthorizedActorNames_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedChangesAuthorizedActorNames();

        assertThat(GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionRuleEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionRuleEditedEvent fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedEvent();

        assertThat(GitHubWebhookBranchProtectionRuleEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookEditedChangesLinearHistoryRequirementEnforcementLevel_shouldEqualItsBuilderCopy() {
        final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel fixture =
                BranchProtectionRuleCatalogFixtures.webhookEditedChangesLinearHistoryRequirementEnforcementLevel();

        assertThat(GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
