package io.github.piotr_janczukowicz.github.webhook.release;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleaseCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseIsCopied() {
        final GitHubWebhookRelease fixture = ReleaseCatalogFixtures.webhookRelease();

        assertThat(GitHubWebhookReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseAssetIsCopied() {
        final GitHubWebhookReleaseAsset fixture = ReleaseCatalogFixtures.webhookReleaseAsset();

        assertThat(GitHubWebhookReleaseAssetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseCreatedEventIsCopied() {
        final GitHubWebhookReleaseCreatedEvent fixture = ReleaseCatalogFixtures.webhookReleaseCreatedEvent();

        assertThat(GitHubWebhookReleaseCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseDeletedEventIsCopied() {
        final GitHubWebhookReleaseDeletedEvent fixture = ReleaseCatalogFixtures.webhookReleaseDeletedEvent();

        assertThat(GitHubWebhookReleaseDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseEditedChangesIsCopied() {
        final GitHubWebhookReleaseEditedChanges fixture = ReleaseCatalogFixtures.webhookReleaseEditedChanges();

        assertThat(GitHubWebhookReleaseEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseEditedChangesMakeLatestIsCopied() {
        final GitHubWebhookReleaseEditedChangesMakeLatest fixture =
                ReleaseCatalogFixtures.webhookReleaseEditedChangesMakeLatest();

        assertThat(GitHubWebhookReleaseEditedChangesMakeLatestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseEditedEventIsCopied() {
        final GitHubWebhookReleaseEditedEvent fixture = ReleaseCatalogFixtures.webhookReleaseEditedEvent();

        assertThat(GitHubWebhookReleaseEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleasePrereleasedEventIsCopied() {
        final GitHubWebhookReleasePrereleasedEvent fixture = ReleaseCatalogFixtures.webhookReleasePrereleasedEvent();

        assertThat(GitHubWebhookReleasePrereleasedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleasePublishedEventIsCopied() {
        final GitHubWebhookReleasePublishedEvent fixture = ReleaseCatalogFixtures.webhookReleasePublishedEvent();

        assertThat(GitHubWebhookReleasePublishedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseReleasedEventIsCopied() {
        final GitHubWebhookReleaseReleasedEvent fixture = ReleaseCatalogFixtures.webhookReleaseReleasedEvent();

        assertThat(GitHubWebhookReleaseReleasedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseUnpublishedEventIsCopied() {
        final GitHubWebhookReleaseUnpublishedEvent fixture = ReleaseCatalogFixtures.webhookReleaseUnpublishedEvent();

        assertThat(GitHubWebhookReleaseUnpublishedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
