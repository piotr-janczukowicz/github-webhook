package io.github.piotr_janczukowicz.github.webhook.release;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleaseCatalogFixturesTest {

    @Test
    void webhookRelease_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRelease fixture = ReleaseCatalogFixtures.webhookRelease();

        assertThat(GitHubWebhookReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookReleaseAsset_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseAsset fixture = ReleaseCatalogFixtures.webhookReleaseAsset();

        assertThat(GitHubWebhookReleaseAssetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookReleaseCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseCreatedEvent fixture = ReleaseCatalogFixtures.webhookReleaseCreatedEvent();

        assertThat(GitHubWebhookReleaseCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleaseDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseDeletedEvent fixture = ReleaseCatalogFixtures.webhookReleaseDeletedEvent();

        assertThat(GitHubWebhookReleaseDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleaseEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseEditedChanges fixture = ReleaseCatalogFixtures.webhookReleaseEditedChanges();

        assertThat(GitHubWebhookReleaseEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleaseEditedChangesMakeLatest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseEditedChangesMakeLatest fixture =
                ReleaseCatalogFixtures.webhookReleaseEditedChangesMakeLatest();

        assertThat(GitHubWebhookReleaseEditedChangesMakeLatestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleaseEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseEditedEvent fixture = ReleaseCatalogFixtures.webhookReleaseEditedEvent();

        assertThat(GitHubWebhookReleaseEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleasePrereleasedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleasePrereleasedEvent fixture = ReleaseCatalogFixtures.webhookReleasePrereleasedEvent();

        assertThat(GitHubWebhookReleasePrereleasedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleasePublishedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleasePublishedEvent fixture = ReleaseCatalogFixtures.webhookReleasePublishedEvent();

        assertThat(GitHubWebhookReleasePublishedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleaseReleasedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseReleasedEvent fixture = ReleaseCatalogFixtures.webhookReleaseReleasedEvent();

        assertThat(GitHubWebhookReleaseReleasedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookReleaseUnpublishedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookReleaseUnpublishedEvent fixture = ReleaseCatalogFixtures.webhookReleaseUnpublishedEvent();

        assertThat(GitHubWebhookReleaseUnpublishedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
