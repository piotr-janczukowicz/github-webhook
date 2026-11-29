package io.github.piotr_janczukowicz.github.webhook.create;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType;

final class CreateCatalogFixtures {

    private CreateCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCreateEvent webhookCreateEvent() {
        return GitHubWebhookCreateEventBuilder.builder()
                .description("description")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .masterBranch("master_branch")
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .pusherType("pusher_type")
                .ref("ref")
                .refType(GitHubWebhookCreateRefType.TAG)
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
