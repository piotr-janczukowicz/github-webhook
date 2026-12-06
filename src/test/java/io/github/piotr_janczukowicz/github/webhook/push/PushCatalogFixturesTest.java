package io.github.piotr_janczukowicz.github.webhook.push;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PushCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitIsCopied() {
        final GitHubWebhookCommit fixture = PushCatalogFixtures.webhookCommit();

        assertThat(GitHubWebhookCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPushEventIsCopied() {
        final GitHubWebhookPushEvent fixture = PushCatalogFixtures.webhookPushEvent();

        assertThat(GitHubWebhookPushEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitHubWebhookRepository fixture = PushCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
