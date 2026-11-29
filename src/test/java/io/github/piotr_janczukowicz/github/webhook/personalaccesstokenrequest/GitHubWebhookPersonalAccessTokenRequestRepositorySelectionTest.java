package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPersonalAccessTokenRequestRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPersonalAccessTokenRequestRepositorySelection> {

    GitHubWebhookPersonalAccessTokenRequestRepositorySelectionTest() {
        super(
                GitHubWebhookPersonalAccessTokenRequestRepositorySelection.class,
                GitHubWebhookPersonalAccessTokenRequestRepositorySelection::of,
                GitHubWebhookPersonalAccessTokenRequestRepositorySelection::value,
                "unknown-value",
                GitHubWebhookPersonalAccessTokenRequestRepositorySelection.UNRECOGNIZED);
    }
}
