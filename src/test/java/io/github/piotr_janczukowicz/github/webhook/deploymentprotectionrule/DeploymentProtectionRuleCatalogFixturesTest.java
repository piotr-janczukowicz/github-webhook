package io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentProtectionRuleCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentProtectionRuleRequestedEventIsCopied() {
        final GitHubWebhookDeploymentProtectionRuleRequestedEvent fixture =
                DeploymentProtectionRuleCatalogFixtures.webhookDeploymentProtectionRuleRequestedEvent();

        assertThat(GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestIsCopied() {
        final GitHubWebhookPullRequest fixture = DeploymentProtectionRuleCatalogFixtures.webhookPullRequest();

        assertThat(GitHubWebhookPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
