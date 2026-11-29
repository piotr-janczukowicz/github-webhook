package io.github.piotr_janczukowicz.github.webhook.gollum;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookGollumPageActionTest extends AbstractOpenStringEnumTest<GitHubWebhookGollumPageAction> {

    GitHubWebhookGollumPageActionTest() {
        super(
                GitHubWebhookGollumPageAction.class,
                GitHubWebhookGollumPageAction::of,
                GitHubWebhookGollumPageAction::value,
                "unknown-value",
                GitHubWebhookGollumPageAction.UNRECOGNIZED);
    }
}
