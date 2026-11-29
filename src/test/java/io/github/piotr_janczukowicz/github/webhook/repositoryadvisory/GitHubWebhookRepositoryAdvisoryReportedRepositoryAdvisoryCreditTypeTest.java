package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType> {

    GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditTypeTest() {
        super(
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType.class,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType::of,
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType::value,
                "unknown-value",
                GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType.UNRECOGNIZED);
    }
}
