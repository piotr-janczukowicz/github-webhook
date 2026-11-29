package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class GithubAppAuthorizationCatalogFixtures {

    private GithubAppAuthorizationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookGithubAppAuthorizationRevokedEvent webhookGithubAppAuthorizationRevokedEvent() {
        return GitHubWebhookGithubAppAuthorizationRevokedEventBuilder.builder()
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
