package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchProtectionConfigurationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionConfigurationDisabledEventIsCopied() {
        final GitHubWebhookBranchProtectionConfigurationDisabledEvent fixture =
                BranchProtectionConfigurationCatalogFixtures.webhookBranchProtectionConfigurationDisabledEvent();

        assertThat(GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchProtectionConfigurationEnabledEventIsCopied() {
        final GitHubWebhookBranchProtectionConfigurationEnabledEvent fixture =
                BranchProtectionConfigurationCatalogFixtures.webhookBranchProtectionConfigurationEnabledEvent();

        assertThat(GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
