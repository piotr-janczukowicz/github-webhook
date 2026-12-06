package io.github.piotr_janczukowicz.github.webhook.member;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MemberCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberAddedChangesIsCopied() {
        final GitHubWebhookMemberAddedChanges fixture = MemberCatalogFixtures.webhookMemberAddedChanges();

        assertThat(GitHubWebhookMemberAddedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberAddedChangesPermissionIsCopied() {
        final GitHubWebhookMemberAddedChangesPermission fixture =
                MemberCatalogFixtures.webhookMemberAddedChangesPermission();

        assertThat(GitHubWebhookMemberAddedChangesPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberAddedChangesRoleNameIsCopied() {
        final GitHubWebhookMemberAddedChangesRoleName fixture =
                MemberCatalogFixtures.webhookMemberAddedChangesRoleName();

        assertThat(GitHubWebhookMemberAddedChangesRoleNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberAddedEventIsCopied() {
        final GitHubWebhookMemberAddedEvent fixture = MemberCatalogFixtures.webhookMemberAddedEvent();

        assertThat(GitHubWebhookMemberAddedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberEditedChangesIsCopied() {
        final GitHubWebhookMemberEditedChanges fixture = MemberCatalogFixtures.webhookMemberEditedChanges();

        assertThat(GitHubWebhookMemberEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberEditedEventIsCopied() {
        final GitHubWebhookMemberEditedEvent fixture = MemberCatalogFixtures.webhookMemberEditedEvent();

        assertThat(GitHubWebhookMemberEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberRemovedEventIsCopied() {
        final GitHubWebhookMemberRemovedEvent fixture = MemberCatalogFixtures.webhookMemberRemovedEvent();

        assertThat(GitHubWebhookMemberRemovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
