package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CustomPropertyCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyCreatedEventIsCopied() {
        final GitHubWebhookCustomPropertyCreatedEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyCreatedEvent();

        assertThat(GitHubWebhookCustomPropertyCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyDeletedEventIsCopied() {
        final GitHubWebhookCustomPropertyDeletedEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyDeletedEvent();

        assertThat(GitHubWebhookCustomPropertyDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyPromoteToEnterpriseEventIsCopied() {
        final GitHubWebhookCustomPropertyPromoteToEnterpriseEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyPromoteToEnterpriseEvent();

        assertThat(GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyUpdatedEventIsCopied() {
        final GitHubWebhookCustomPropertyUpdatedEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyUpdatedEvent();

        assertThat(GitHubWebhookCustomPropertyUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationCustomPropertyIsCopied() {
        final GitHubWebhookOrganizationCustomProperty fixture =
                CustomPropertyCatalogFixtures.webhookOrganizationCustomProperty();

        assertThat(GitHubWebhookOrganizationCustomPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
