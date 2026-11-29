package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;

final class SecretScanningAlertLocationCatalogFixtures {

    private SecretScanningAlertLocationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSecretScanningAlertLocationCreatedEvent webhookSecretScanningAlertLocationCreatedEvent() {
        return GitHubWebhookSecretScanningAlertLocationCreatedEventBuilder.builder()
                .alert(CommonCatalogFixtures.webhookSecretScanningAlertCreatedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .location(webhookSecretScanningAlertLocationCreatedLocation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecretScanningAlertLocationCreatedLocation webhookSecretScanningAlertLocationCreatedLocation() {
        return GitHubWebhookSecretScanningAlertLocationCreatedLocationBuilder.builder()
                .type(GitHubWebhookSecretScanningAlertLocationCreatedLocationType.COMMIT)
                .details(webhookSecretScanningAlertLocationCreatedLocationDetails())
                .build();
    }

    static GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails
            webhookSecretScanningAlertLocationCreatedLocationDetails() {
        return GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder.builder()
                .path(".github/workflows/build.yml")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .blobUrl("blob_url")
                .commitSha("302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .commitUrl(
                        "https://github.com/octocat/Hello-World/wiki/_compare/302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#discussion_r12")
                .build();
    }
}
