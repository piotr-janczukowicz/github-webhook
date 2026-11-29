package io.github.piotr_janczukowicz.github.webhook.orgblock;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrgBlockCatalogFixturesTest {

    @Test
    void webhookOrgBlockBlockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrgBlockBlockedEvent fixture = OrgBlockCatalogFixtures.webhookOrgBlockBlockedEvent();

        assertThat(GitHubWebhookOrgBlockBlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrgBlockUnblockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrgBlockUnblockedEvent fixture = OrgBlockCatalogFixtures.webhookOrgBlockUnblockedEvent();

        assertThat(GitHubWebhookOrgBlockUnblockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
