package io.github.piotr_janczukowicz.github.webhook.release;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookReleaseUnpublishedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenReleaseIsNull() {
        final GitHubWebhookReleaseUnpublishedEventBuilder builder = GitHubWebhookReleaseUnpublishedEventBuilder.builder(
                        ReleaseCatalogFixtures.webhookReleaseUnpublishedEvent())
                .release(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("release");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubWebhookReleaseUnpublishedEventBuilder builder = GitHubWebhookReleaseUnpublishedEventBuilder.builder(
                        ReleaseCatalogFixtures.webhookReleaseUnpublishedEvent())
                .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }
}
