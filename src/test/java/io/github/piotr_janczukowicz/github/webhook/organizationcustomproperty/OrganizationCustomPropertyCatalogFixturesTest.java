package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationCustomPropertyCatalogFixturesTest {

    @Test
    void webhookCustomPropertyForOrganization_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCustomPropertyForOrganization fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookCustomPropertyForOrganization();

        assertThat(GitHubWebhookCustomPropertyForOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationCustomPropertyCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationCustomPropertyCreatedEvent fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookOrganizationCustomPropertyCreatedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationCustomPropertyDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationCustomPropertyDeletedEvent fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookOrganizationCustomPropertyDeletedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationCustomPropertyUpdatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationCustomPropertyUpdatedEvent fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookOrganizationCustomPropertyUpdatedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
