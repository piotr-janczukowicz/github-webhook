package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverityTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity> {

    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverityTest() {
        super(
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity.class,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity::of,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity::value,
                "unknown-value",
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity.UNRECOGNIZED);
    }
}
