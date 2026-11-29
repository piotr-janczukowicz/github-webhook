package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectColumnMovedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectColumnIsNull() {
        final GitHubWebhookProjectColumnMovedEventBuilder builder = GitHubWebhookProjectColumnMovedEventBuilder.builder(
                        ProjectColumnCatalogFixtures.webhookProjectColumnMovedEvent())
                .projectColumn(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectColumn");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookProjectColumnMovedEventBuilder builder = GitHubWebhookProjectColumnMovedEventBuilder.builder(
                        ProjectColumnCatalogFixtures.webhookProjectColumnMovedEvent())
                .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
