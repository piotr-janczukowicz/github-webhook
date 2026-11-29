package io.github.piotr_janczukowicz.github.webhook.membership;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MembershipCatalogFixturesTest {

    @Test
    void webhookMembershipAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMembershipAddedEvent fixture = MembershipCatalogFixtures.webhookMembershipAddedEvent();

        assertThat(GitHubWebhookMembershipAddedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMembershipRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMembershipRemovedEvent fixture = MembershipCatalogFixtures.webhookMembershipRemovedEvent();

        assertThat(GitHubWebhookMembershipRemovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeam fixture = MembershipCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamParent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamParent fixture = MembershipCatalogFixtures.webhookTeamParent();

        assertThat(GitHubWebhookTeamParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
