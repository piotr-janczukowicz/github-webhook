package io.github.piotr_janczukowicz.github.webhook.project;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectReopenedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIsNull() {
        final GitHubWebhookProjectReopenedEventBuilder builder = GitHubWebhookProjectReopenedEventBuilder.builder(
                        ProjectCatalogFixtures.webhookProjectReopenedEvent())
                .project(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("project");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookProjectReopenedEventBuilder builder = GitHubWebhookProjectReopenedEventBuilder.builder(
                        ProjectCatalogFixtures.webhookProjectReopenedEvent())
                .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
