package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState> {

    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryStateTest() {
        super(
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState.class,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState::of,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState::value,
                "unknown-value",
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState.UNRECOGNIZED);
    }
}
