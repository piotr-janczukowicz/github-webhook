package io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationCustomPropertyValuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationCustomPropertyValuesUpdatedEventIsCopied() {
        final GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent fixture =
                OrganizationCustomPropertyValuesCatalogFixtures.webhookOrganizationCustomPropertyValuesUpdatedEvent();

        assertThat(GitHubWebhookOrganizationCustomPropertyValuesUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
