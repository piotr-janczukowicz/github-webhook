package io.github.piotr_janczukowicz.github.webhook.delete;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType;

final class DeleteCatalogFixtures {

    private DeleteCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDeleteEvent webhookDeleteEvent() {
        return GitHubWebhookDeleteEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .pusherType("pusher_type")
                .ref("ref")
                .refType(GitHubWebhookCreateRefType.TAG)
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
