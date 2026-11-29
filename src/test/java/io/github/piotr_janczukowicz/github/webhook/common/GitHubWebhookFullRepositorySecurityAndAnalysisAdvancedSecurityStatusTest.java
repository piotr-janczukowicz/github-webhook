package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus> {

    GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatusTest() {
        super(
                GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus.class,
                GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus::of,
                GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus::value,
                "unknown-value",
                GitHubWebhookFullRepositorySecurityAndAnalysisAdvancedSecurityStatus.UNRECOGNIZED);
    }
}
