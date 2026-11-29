package io.github.piotr_janczukowicz.github.webhook.meta;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MetaCatalogFixturesTest {

    @Test
    void webhookMetaDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMetaDeletedEvent fixture = MetaCatalogFixtures.webhookMetaDeletedEvent();

        assertThat(GitHubWebhookMetaDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMetaDeletedHook_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMetaDeletedHook fixture = MetaCatalogFixtures.webhookMetaDeletedHook();

        assertThat(GitHubWebhookMetaDeletedHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMetaDeletedHookConfig_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMetaDeletedHookConfig fixture = MetaCatalogFixtures.webhookMetaDeletedHookConfig();

        assertThat(GitHubWebhookMetaDeletedHookConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
