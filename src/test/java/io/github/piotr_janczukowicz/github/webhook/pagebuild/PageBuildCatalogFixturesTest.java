package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PageBuildCatalogFixturesTest {

    @Test
    void webhookPageBuildEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPageBuildEvent fixture = PageBuildCatalogFixtures.webhookPageBuildEvent();

        assertThat(GitHubWebhookPageBuildEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPageBuildValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPageBuildValue fixture = PageBuildCatalogFixtures.webhookPageBuildValue();

        assertThat(GitHubWebhookPageBuildValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPageBuildValueError_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPageBuildValueError fixture = PageBuildCatalogFixtures.webhookPageBuildValueError();

        assertThat(GitHubWebhookPageBuildValueErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
