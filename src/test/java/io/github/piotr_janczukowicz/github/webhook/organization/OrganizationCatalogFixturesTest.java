package io.github.piotr_janczukowicz.github.webhook.organization;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMembershipIsCopied() {
        final GitHubWebhookMembership fixture = OrganizationCatalogFixtures.webhookMembership();

        assertThat(GitHubWebhookMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationDeletedEventIsCopied() {
        final GitHubWebhookOrganizationDeletedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationDeletedEvent();

        assertThat(GitHubWebhookOrganizationDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationMemberAddedEventIsCopied() {
        final GitHubWebhookOrganizationMemberAddedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberAddedEvent();

        assertThat(GitHubWebhookOrganizationMemberAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationMemberInvitedEventIsCopied() {
        final GitHubWebhookOrganizationMemberInvitedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberInvitedEvent();

        assertThat(GitHubWebhookOrganizationMemberInvitedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationMemberInvitedInvitationIsCopied() {
        final GitHubWebhookOrganizationMemberInvitedInvitation fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberInvitedInvitation();

        assertThat(GitHubWebhookOrganizationMemberInvitedInvitationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationMemberRemovedEventIsCopied() {
        final GitHubWebhookOrganizationMemberRemovedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberRemovedEvent();

        assertThat(GitHubWebhookOrganizationMemberRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRenamedChangesIsCopied() {
        final GitHubWebhookOrganizationRenamedChanges fixture =
                OrganizationCatalogFixtures.webhookOrganizationRenamedChanges();

        assertThat(GitHubWebhookOrganizationRenamedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookOrganizationRenamedEventIsCopied() {
        final GitHubWebhookOrganizationRenamedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationRenamedEvent();

        assertThat(GitHubWebhookOrganizationRenamedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
