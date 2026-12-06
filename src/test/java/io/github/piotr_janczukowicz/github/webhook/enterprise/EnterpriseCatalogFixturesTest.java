package io.github.piotr_janczukowicz.github.webhook.enterprise;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEnterpriseAnonymousAccessDisabledEventIsCopied() {
        final GitHubWebhookEnterpriseAnonymousAccessDisabledEvent fixture =
                EnterpriseCatalogFixtures.webhookEnterpriseAnonymousAccessDisabledEvent();

        assertThat(GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEnterpriseAnonymousAccessEnabledEventIsCopied() {
        final GitHubWebhookEnterpriseAnonymousAccessEnabledEvent fixture =
                EnterpriseCatalogFixtures.webhookEnterpriseAnonymousAccessEnabledEvent();

        assertThat(GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
