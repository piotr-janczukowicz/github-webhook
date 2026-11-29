package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectColumnCreatedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectColumnIsNull() {
        final GitHubWebhookProjectColumnCreatedEventBuilder builder =
                GitHubWebhookProjectColumnCreatedEventBuilder.builder(
                                ProjectColumnCatalogFixtures.webhookProjectColumnCreatedEvent())
                        .projectColumn(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectColumn");
    }
}
