package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookProjectsV2StatusUpdateStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookProjectsV2StatusUpdateStatus> {

    GitHubWebhookProjectsV2StatusUpdateStatusTest() {
        super(
                GitHubWebhookProjectsV2StatusUpdateStatus.class,
                GitHubWebhookProjectsV2StatusUpdateStatus::of,
                GitHubWebhookProjectsV2StatusUpdateStatus::value,
                "unknown-value",
                GitHubWebhookProjectsV2StatusUpdateStatus.UNRECOGNIZED);
    }
}
