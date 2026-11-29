package io.github.piotr_janczukowicz.github.webhook.repositoryimport;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryImportCatalogFixturesTest {

    @Test
    void webhookRepositoryImportEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryImportEvent fixture =
                RepositoryImportCatalogFixtures.webhookRepositoryImportEvent();

        assertThat(GitHubWebhookRepositoryImportEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
