package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookInstallationRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookInstallationRepositorySelection> {

    GitHubWebhookInstallationRepositorySelectionTest() {
        super(
                GitHubWebhookInstallationRepositorySelection.class,
                GitHubWebhookInstallationRepositorySelection::of,
                GitHubWebhookInstallationRepositorySelection::value,
                "unknown-value",
                GitHubWebhookInstallationRepositorySelection.UNRECOGNIZED);
    }
}
