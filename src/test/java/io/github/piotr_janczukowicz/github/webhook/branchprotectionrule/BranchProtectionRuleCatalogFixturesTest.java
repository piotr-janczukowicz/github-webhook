package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchProtectionRuleCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleIsCopied() {
        final GitHubWebhookBranchProtectionRule fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRule();

        assertThat(GitHubWebhookBranchProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleCreatedEventIsCopied() {
        final GitHubWebhookBranchProtectionRuleCreatedEvent fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleCreatedEvent();

        assertThat(GitHubWebhookBranchProtectionRuleCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleDeletedEventIsCopied() {
        final GitHubWebhookBranchProtectionRuleDeletedEvent fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleDeletedEvent();

        assertThat(GitHubWebhookBranchProtectionRuleDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleEditedChangesIsCopied() {
        final GitHubWebhookBranchProtectionRuleEditedChanges fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedChanges();

        assertThat(GitHubWebhookBranchProtectionRuleEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleEditedChangesAdminEnforcedIsCopied() {
        final GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforced fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedChangesAdminEnforced();

        assertThat(GitHubWebhookBranchProtectionRuleEditedChangesAdminEnforcedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesIsCopied() {
        final GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNames fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedChangesAuthorizedActorNames();

        assertThat(GitHubWebhookBranchProtectionRuleEditedChangesAuthorizedActorNamesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionRuleEditedEventIsCopied() {
        final GitHubWebhookBranchProtectionRuleEditedEvent fixture =
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRuleEditedEvent();

        assertThat(GitHubWebhookBranchProtectionRuleEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEditedChangesLinearHistoryRequirementEnforcementLevelIsCopied() {
        final GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevel fixture =
                BranchProtectionRuleCatalogFixtures.webhookEditedChangesLinearHistoryRequirementEnforcementLevel();

        assertThat(GitHubWebhookEditedChangesLinearHistoryRequirementEnforcementLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
