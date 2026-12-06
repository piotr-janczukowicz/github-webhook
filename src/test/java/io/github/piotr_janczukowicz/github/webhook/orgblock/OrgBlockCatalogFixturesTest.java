package io.github.piotr_janczukowicz.github.webhook.orgblock;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrgBlockCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrgBlockBlockedEventIsCopied() {
        final GitHubWebhookOrgBlockBlockedEvent fixture = OrgBlockCatalogFixtures.webhookOrgBlockBlockedEvent();

        assertThat(GitHubWebhookOrgBlockBlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrgBlockUnblockedEventIsCopied() {
        final GitHubWebhookOrgBlockUnblockedEvent fixture = OrgBlockCatalogFixtures.webhookOrgBlockUnblockedEvent();

        assertThat(GitHubWebhookOrgBlockUnblockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
