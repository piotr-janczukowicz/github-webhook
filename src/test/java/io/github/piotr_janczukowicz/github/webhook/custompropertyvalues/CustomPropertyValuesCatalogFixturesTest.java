package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CustomPropertyValuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCustomPropertyValuesUpdatedEventIsCopied() {
        final GitHubWebhookCustomPropertyValuesUpdatedEvent fixture =
                CustomPropertyValuesCatalogFixtures.webhookCustomPropertyValuesUpdatedEvent();

        assertThat(GitHubWebhookCustomPropertyValuesUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
