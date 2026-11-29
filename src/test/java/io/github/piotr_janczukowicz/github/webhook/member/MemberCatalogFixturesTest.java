package io.github.piotr_janczukowicz.github.webhook.member;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MemberCatalogFixturesTest {

    @Test
    void webhookMemberAddedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberAddedChanges fixture = MemberCatalogFixtures.webhookMemberAddedChanges();

        assertThat(GitHubWebhookMemberAddedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMemberAddedChangesPermission_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberAddedChangesPermission fixture =
                MemberCatalogFixtures.webhookMemberAddedChangesPermission();

        assertThat(GitHubWebhookMemberAddedChangesPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMemberAddedChangesRoleName_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberAddedChangesRoleName fixture =
                MemberCatalogFixtures.webhookMemberAddedChangesRoleName();

        assertThat(GitHubWebhookMemberAddedChangesRoleNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMemberAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberAddedEvent fixture = MemberCatalogFixtures.webhookMemberAddedEvent();

        assertThat(GitHubWebhookMemberAddedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMemberEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberEditedChanges fixture = MemberCatalogFixtures.webhookMemberEditedChanges();

        assertThat(GitHubWebhookMemberEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMemberEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberEditedEvent fixture = MemberCatalogFixtures.webhookMemberEditedEvent();

        assertThat(GitHubWebhookMemberEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMemberRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMemberRemovedEvent fixture = MemberCatalogFixtures.webhookMemberRemovedEvent();

        assertThat(GitHubWebhookMemberRemovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
