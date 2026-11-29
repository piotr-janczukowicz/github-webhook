package io.github.piotr_janczukowicz.github.webhook.repositorydispatch;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryDispatchCatalogFixturesTest {

    @Test
    void webhookRepositoryDispatchEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryDispatchEvent fixture =
                RepositoryDispatchCatalogFixtures.webhookRepositoryDispatchEvent();

        assertThat(GitHubWebhookRepositoryDispatchEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
