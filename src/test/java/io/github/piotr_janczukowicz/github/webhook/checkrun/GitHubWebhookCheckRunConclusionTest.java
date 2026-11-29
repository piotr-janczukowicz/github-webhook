package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckRunConclusionTest extends AbstractOpenStringEnumTest<GitHubWebhookCheckRunConclusion> {

    GitHubWebhookCheckRunConclusionTest() {
        super(
                GitHubWebhookCheckRunConclusion.class,
                GitHubWebhookCheckRunConclusion::of,
                GitHubWebhookCheckRunConclusion::value,
                "unknown-value",
                GitHubWebhookCheckRunConclusion.UNRECOGNIZED);
    }
}
