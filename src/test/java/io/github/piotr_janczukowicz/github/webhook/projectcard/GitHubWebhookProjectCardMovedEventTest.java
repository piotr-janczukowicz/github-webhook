package io.github.piotr_janczukowicz.github.webhook.projectcard;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectCardMovedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectCardIsNull() {
        final GitHubWebhookProjectCardMovedEventBuilder builder = GitHubWebhookProjectCardMovedEventBuilder.builder(
                        ProjectCardCatalogFixtures.webhookProjectCardMovedEvent())
                .projectCard(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectCard");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookProjectCardMovedEventBuilder builder = GitHubWebhookProjectCardMovedEventBuilder.builder(
                        ProjectCardCatalogFixtures.webhookProjectCardMovedEvent())
                .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
