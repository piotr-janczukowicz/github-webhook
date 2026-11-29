package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class PersonalAccessTokenRequestCatalogFixtures {

    private PersonalAccessTokenRequestCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookPersonalAccessTokenRequest webhookPersonalAccessTokenRequest() {
        return GitHubWebhookPersonalAccessTokenRequestBuilder.builder()
                .id(3_000_000_000L)
                .owner(CommonCatalogFixtures.webhookSimpleUser())
                .permissionsAdded(webhookPersonalAccessTokenRequestPermissionsAdded())
                .permissionsUpgraded(webhookPersonalAccessTokenRequestPermissionsAdded())
                .permissionsResult(webhookPersonalAccessTokenRequestPermissionsAdded())
                .repositorySelection(GitHubWebhookPersonalAccessTokenRequestRepositorySelection.NONE)
                .repositoryCount(1)
                .repositories(List.of(CommonCatalogFixtures.webhookInstallationCreatedRepository()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenId(3_000_000_000L)
                .tokenName("token_name")
                .tokenExpired(true)
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenLastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookPersonalAccessTokenRequestApprovedEvent webhookPersonalAccessTokenRequestApprovedEvent() {
        return GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder.builder()
                .personalAccessTokenRequest(webhookPersonalAccessTokenRequest())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .build();
    }

    static GitHubWebhookPersonalAccessTokenRequestCancelledEvent webhookPersonalAccessTokenRequestCancelledEvent() {
        return GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder.builder()
                .personalAccessTokenRequest(webhookPersonalAccessTokenRequest())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .build();
    }

    static GitHubWebhookPersonalAccessTokenRequestCreatedEvent webhookPersonalAccessTokenRequestCreatedEvent() {
        return GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder.builder()
                .personalAccessTokenRequest(webhookPersonalAccessTokenRequest())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .build();
    }

    static GitHubWebhookPersonalAccessTokenRequestDeniedEvent webhookPersonalAccessTokenRequestDeniedEvent() {
        return GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder.builder()
                .personalAccessTokenRequest(webhookPersonalAccessTokenRequest())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .build();
    }

    static GitHubWebhookPersonalAccessTokenRequestPermissionsAdded webhookPersonalAccessTokenRequestPermissionsAdded() {
        return GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder.builder()
                .organization(Map.of("key", "value"))
                .repository(Map.of("key", "value"))
                .other(Map.of("key", "value"))
                .build();
    }
}
