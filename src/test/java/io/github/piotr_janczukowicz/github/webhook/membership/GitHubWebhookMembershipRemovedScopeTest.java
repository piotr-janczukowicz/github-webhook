package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMembershipRemovedScopeTest extends AbstractOpenStringEnumTest<GitHubWebhookMembershipRemovedScope> {

    GitHubWebhookMembershipRemovedScopeTest() {
        super(
                GitHubWebhookMembershipRemovedScope.class,
                GitHubWebhookMembershipRemovedScope::of,
                GitHubWebhookMembershipRemovedScope::value,
                "unknown-value",
                GitHubWebhookMembershipRemovedScope.UNRECOGNIZED);
    }
}
