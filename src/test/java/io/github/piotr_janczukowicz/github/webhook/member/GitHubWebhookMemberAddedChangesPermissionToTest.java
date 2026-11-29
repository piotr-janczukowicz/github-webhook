package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMemberAddedChangesPermissionToTest
        extends AbstractOpenStringEnumTest<GitHubWebhookMemberAddedChangesPermissionTo> {

    GitHubWebhookMemberAddedChangesPermissionToTest() {
        super(
                GitHubWebhookMemberAddedChangesPermissionTo.class,
                GitHubWebhookMemberAddedChangesPermissionTo::of,
                GitHubWebhookMemberAddedChangesPermissionTo::value,
                "unknown-value",
                GitHubWebhookMemberAddedChangesPermissionTo.UNRECOGNIZED);
    }
}
