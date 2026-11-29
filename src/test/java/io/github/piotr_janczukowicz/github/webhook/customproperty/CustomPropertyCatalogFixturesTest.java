package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CustomPropertyCatalogFixturesTest {

    @Test
    void webhookCustomPropertyCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyCreatedEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyCreatedEvent();

        assertThat(GitHubWebhookCustomPropertyCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCustomPropertyDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyDeletedEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyDeletedEvent();

        assertThat(GitHubWebhookCustomPropertyDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCustomPropertyPromoteToEnterpriseEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyPromoteToEnterpriseEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyPromoteToEnterpriseEvent();

        assertThat(GitHubWebhookCustomPropertyPromoteToEnterpriseEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCustomPropertyUpdatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyUpdatedEvent fixture =
                CustomPropertyCatalogFixtures.webhookCustomPropertyUpdatedEvent();

        assertThat(GitHubWebhookCustomPropertyUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationCustomProperty_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationCustomProperty fixture =
                CustomPropertyCatalogFixtures.webhookOrganizationCustomProperty();

        assertThat(GitHubWebhookOrganizationCustomPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
