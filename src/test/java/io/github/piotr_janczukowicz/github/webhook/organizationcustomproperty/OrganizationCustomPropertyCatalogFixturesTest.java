package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationCustomPropertyCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyForOrganizationIsCopied() {
        final GitHubWebhookCustomPropertyForOrganization fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookCustomPropertyForOrganization();

        assertThat(GitHubWebhookCustomPropertyForOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationCustomPropertyCreatedEventIsCopied() {
        final GitHubWebhookOrganizationCustomPropertyCreatedEvent fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookOrganizationCustomPropertyCreatedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationCustomPropertyDeletedEventIsCopied() {
        final GitHubWebhookOrganizationCustomPropertyDeletedEvent fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookOrganizationCustomPropertyDeletedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationCustomPropertyUpdatedEventIsCopied() {
        final GitHubWebhookOrganizationCustomPropertyUpdatedEvent fixture =
                OrganizationCustomPropertyCatalogFixtures.webhookOrganizationCustomPropertyUpdatedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
