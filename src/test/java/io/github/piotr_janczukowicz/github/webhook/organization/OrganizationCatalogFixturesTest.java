package io.github.piotr_janczukowicz.github.webhook.organization;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationCatalogFixturesTest {

    @Test
    void webhookMembership_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMembership fixture = OrganizationCatalogFixtures.webhookMembership();

        assertThat(GitHubWebhookMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationDeletedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationDeletedEvent();

        assertThat(GitHubWebhookOrganizationDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationMemberAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationMemberAddedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberAddedEvent();

        assertThat(GitHubWebhookOrganizationMemberAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationMemberInvitedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationMemberInvitedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberInvitedEvent();

        assertThat(GitHubWebhookOrganizationMemberInvitedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationMemberInvitedInvitation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationMemberInvitedInvitation fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberInvitedInvitation();

        assertThat(GitHubWebhookOrganizationMemberInvitedInvitationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationMemberRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationMemberRemovedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationMemberRemovedEvent();

        assertThat(GitHubWebhookOrganizationMemberRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRenamedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRenamedChanges fixture =
                OrganizationCatalogFixtures.webhookOrganizationRenamedChanges();

        assertThat(GitHubWebhookOrganizationRenamedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookOrganizationRenamedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookOrganizationRenamedEvent fixture =
                OrganizationCatalogFixtures.webhookOrganizationRenamedEvent();

        assertThat(GitHubWebhookOrganizationRenamedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
