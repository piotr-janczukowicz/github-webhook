package io.github.piotr_janczukowicz.github.webhook.gollum;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.List;

final class GollumCatalogFixtures {

    private GollumCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookGollumEvent webhookGollumEvent() {
        return GitHubWebhookGollumEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .pages(List.of(webhookGollumPage()))
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookGollumPage webhookGollumPage() {
        return GitHubWebhookGollumPageBuilder.builder()
                .action(GitHubWebhookGollumPageAction.CREATED)
                .htmlUrl("html_url")
                .pageName("page_name")
                .sha("sha")
                .summary("summary")
                .title("title")
                .build();
    }
}
