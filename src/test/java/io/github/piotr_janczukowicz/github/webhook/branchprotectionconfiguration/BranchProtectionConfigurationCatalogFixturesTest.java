package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchProtectionConfigurationCatalogFixturesTest {

    @Test
    void webhookBranchProtectionConfigurationDisabledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionConfigurationDisabledEvent fixture =
                BranchProtectionConfigurationCatalogFixtures.webhookBranchProtectionConfigurationDisabledEvent();

        assertThat(GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookBranchProtectionConfigurationEnabledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBranchProtectionConfigurationEnabledEvent fixture =
                BranchProtectionConfigurationCatalogFixtures.webhookBranchProtectionConfigurationEnabledEvent();

        assertThat(GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
