package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookProjectsV2ItemContentTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookProjectsV2ItemContentType> {

    GitHubWebhookProjectsV2ItemContentTypeTest() {
        super(
                GitHubWebhookProjectsV2ItemContentType.class,
                GitHubWebhookProjectsV2ItemContentType::of,
                GitHubWebhookProjectsV2ItemContentType::value,
                "unknown-value",
                GitHubWebhookProjectsV2ItemContentType.UNRECOGNIZED);
    }
}
