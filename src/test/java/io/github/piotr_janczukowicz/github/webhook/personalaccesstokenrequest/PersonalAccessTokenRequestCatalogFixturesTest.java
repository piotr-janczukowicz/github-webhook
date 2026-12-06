package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PersonalAccessTokenRequestCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPersonalAccessTokenRequestIsCopied() {
        final GitHubWebhookPersonalAccessTokenRequest fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequest();

        assertThat(GitHubWebhookPersonalAccessTokenRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPersonalAccessTokenRequestApprovedEventIsCopied() {
        final GitHubWebhookPersonalAccessTokenRequestApprovedEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestApprovedEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestApprovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPersonalAccessTokenRequestCancelledEventIsCopied() {
        final GitHubWebhookPersonalAccessTokenRequestCancelledEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestCancelledEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPersonalAccessTokenRequestCreatedEventIsCopied() {
        final GitHubWebhookPersonalAccessTokenRequestCreatedEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestCreatedEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPersonalAccessTokenRequestDeniedEventIsCopied() {
        final GitHubWebhookPersonalAccessTokenRequestDeniedEvent fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestDeniedEvent();

        assertThat(GitHubWebhookPersonalAccessTokenRequestDeniedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPersonalAccessTokenRequestPermissionsAddedIsCopied() {
        final GitHubWebhookPersonalAccessTokenRequestPermissionsAdded fixture =
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestPermissionsAdded();

        assertThat(GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
