package io.github.piotr_janczukowicz.github.webhook.teamadd;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TeamAddCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamIsCopied() {
        final GitHubWebhookTeam fixture = TeamAddCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamAddEventIsCopied() {
        final GitHubWebhookTeamAddEvent fixture = TeamAddCatalogFixtures.webhookTeamAddEvent();

        assertThat(GitHubWebhookTeamAddEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamParentIsCopied() {
        final GitHubWebhookTeamParent fixture = TeamAddCatalogFixtures.webhookTeamParent();

        assertThat(GitHubWebhookTeamParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
