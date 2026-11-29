package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMembershipAddedScopeTest extends AbstractOpenStringEnumTest<GitHubWebhookMembershipAddedScope> {

    GitHubWebhookMembershipAddedScopeTest() {
        super(
                GitHubWebhookMembershipAddedScope.class,
                GitHubWebhookMembershipAddedScope::of,
                GitHubWebhookMembershipAddedScope::value,
                "unknown-value",
                GitHubWebhookMembershipAddedScope.UNRECOGNIZED);
    }
}
