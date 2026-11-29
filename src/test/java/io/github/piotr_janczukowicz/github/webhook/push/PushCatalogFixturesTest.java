package io.github.piotr_janczukowicz.github.webhook.push;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PushCatalogFixturesTest {

    @Test
    void webhookCommit_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCommit fixture = PushCatalogFixtures.webhookCommit();

        assertThat(GitHubWebhookCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPushEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPushEvent fixture = PushCatalogFixtures.webhookPushEvent();

        assertThat(GitHubWebhookPushEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepository fixture = PushCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
