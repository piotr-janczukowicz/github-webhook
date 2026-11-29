package io.github.piotr_janczukowicz.github.webhook.star;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookStarDeletedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubWebhookStarDeletedEventBuilder builder = GitHubWebhookStarDeletedEventBuilder.builder(
                        StarCatalogFixtures.webhookStarDeletedEvent())
                .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookStarDeletedEventBuilder builder = GitHubWebhookStarDeletedEventBuilder.builder(
                        StarCatalogFixtures.webhookStarDeletedEvent())
                .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
