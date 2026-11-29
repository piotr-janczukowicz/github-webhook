package io.github.piotr_janczukowicz.github.webhook.workflowdispatch;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.Map;

final class WorkflowDispatchCatalogFixtures {

    private WorkflowDispatchCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookWorkflowDispatchEvent webhookWorkflowDispatchEvent() {
        return GitHubWebhookWorkflowDispatchEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .inputs(Map.of("key", "value"))
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .workflow("workflow")
                .build();
    }
}
