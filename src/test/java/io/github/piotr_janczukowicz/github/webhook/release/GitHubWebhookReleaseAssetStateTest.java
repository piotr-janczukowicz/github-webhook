package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookReleaseAssetStateTest extends AbstractOpenStringEnumTest<GitHubWebhookReleaseAssetState> {

    GitHubWebhookReleaseAssetStateTest() {
        super(
                GitHubWebhookReleaseAssetState.class,
                GitHubWebhookReleaseAssetState::of,
                GitHubWebhookReleaseAssetState::value,
                "unknown-value",
                GitHubWebhookReleaseAssetState.UNRECOGNIZED);
    }
}
