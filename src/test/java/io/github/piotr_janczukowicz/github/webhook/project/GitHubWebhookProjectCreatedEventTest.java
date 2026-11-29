package io.github.piotr_janczukowicz.github.webhook.project;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectCreatedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIsNull() {
        final GitHubWebhookProjectCreatedEventBuilder builder = GitHubWebhookProjectCreatedEventBuilder.builder(
                        ProjectCatalogFixtures.webhookProjectCreatedEvent())
                .project(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("project");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookProjectCreatedEventBuilder builder = GitHubWebhookProjectCreatedEventBuilder.builder(
                        ProjectCatalogFixtures.webhookProjectCreatedEvent())
                .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
