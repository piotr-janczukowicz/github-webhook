package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PageBuildCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPageBuildEventIsCopied() {
        final GitHubWebhookPageBuildEvent fixture = PageBuildCatalogFixtures.webhookPageBuildEvent();

        assertThat(GitHubWebhookPageBuildEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPageBuildValueIsCopied() {
        final GitHubWebhookPageBuildValue fixture = PageBuildCatalogFixtures.webhookPageBuildValue();

        assertThat(GitHubWebhookPageBuildValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPageBuildValueErrorIsCopied() {
        final GitHubWebhookPageBuildValueError fixture = PageBuildCatalogFixtures.webhookPageBuildValueError();

        assertThat(GitHubWebhookPageBuildValueErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
