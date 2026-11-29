package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRequiredLinearHistoryTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRequiredLinearHistoryType> {

    GitHubWebhookRequiredLinearHistoryTypeTest() {
        super(
                GitHubWebhookRequiredLinearHistoryType.class,
                GitHubWebhookRequiredLinearHistoryType::of,
                GitHubWebhookRequiredLinearHistoryType::value,
                "unknown-value",
                GitHubWebhookRequiredLinearHistoryType.UNRECOGNIZED);
    }
}
