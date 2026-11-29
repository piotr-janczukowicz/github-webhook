package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevelTest
        extends AbstractOpenStringEnumTest<GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel> {

    GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevelTest() {
        super(
                GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.class,
                GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel::of,
                GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel::value,
                "unknown-value",
                GitHubWebhookBranchProtectionRuleAllowDeletionsEnforcementLevel.UNRECOGNIZED);
    }
}
