package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GithubAppAuthorizationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookGithubAppAuthorizationRevokedEventIsCopied() {
        final GitHubWebhookGithubAppAuthorizationRevokedEvent fixture =
                GithubAppAuthorizationCatalogFixtures.webhookGithubAppAuthorizationRevokedEvent();

        assertThat(GitHubWebhookGithubAppAuthorizationRevokedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
