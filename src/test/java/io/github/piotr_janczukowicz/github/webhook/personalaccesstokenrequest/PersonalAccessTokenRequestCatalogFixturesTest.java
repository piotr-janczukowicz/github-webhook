package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PersonalAccessTokenRequestCatalogFixturesTest {

    @Test
    void webhookPersonalAccessTokenRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPersonalAccessTokenRequest fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequest();

        assertThat(GitHubWebhookPersonalAccessTokenRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPersonalAccessTokenRequestApprovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPersonalAccessTokenRequestApprovedEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestApprovedEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPersonalAccessTokenRequestCancelledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPersonalAccessTokenRequestCancelledEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestCancelledEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPersonalAccessTokenRequestCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPersonalAccessTokenRequestCreatedEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestCreatedEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPersonalAccessTokenRequestDeniedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPersonalAccessTokenRequestDeniedEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestDeniedEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPersonalAccessTokenRequestPermissionsAdded_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPersonalAccessTokenRequestPermissionsAdded fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestPermissionsAdded();

        assertThat(GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
