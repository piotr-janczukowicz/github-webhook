package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookWorkflowsTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookWorkflowsType> {

    GitHubWebhookWorkflowsTypeTest() {
        super(
                GitHubWebhookWorkflowsType.class,
                GitHubWebhookWorkflowsType::of,
                GitHubWebhookWorkflowsType::value,
                "unknown-value",
                GitHubWebhookWorkflowsType.UNRECOGNIZED);
    }
}
