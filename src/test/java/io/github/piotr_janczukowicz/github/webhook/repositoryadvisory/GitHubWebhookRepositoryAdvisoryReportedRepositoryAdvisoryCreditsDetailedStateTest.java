package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedStateTest
        extends AbstractOpenStringEnumTest<
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState> {

    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedStateTest() {
        super(
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState.class,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState::of,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState::value,
                "unknown-value",
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState.UNRECOGNIZED);
    }
}
