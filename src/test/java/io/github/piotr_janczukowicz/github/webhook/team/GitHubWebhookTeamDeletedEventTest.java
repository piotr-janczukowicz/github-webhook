package io.github.piotr_janczukowicz.github.webhook.team;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookTeamDeletedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIsNull() {
        final GitHubWebhookTeamDeletedEventBuilder builder = GitHubWebhookTeamDeletedEventBuilder.builder(
                        TeamCatalogFixtures.webhookTeamDeletedEvent())
                .organization(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organization");
    }

    @Test
    void constructor_shouldRefuseNull_whenTeamIsNull() {
        final GitHubWebhookTeamDeletedEventBuilder builder = GitHubWebhookTeamDeletedEventBuilder.builder(
                        TeamCatalogFixtures.webhookTeamDeletedEvent())
                .team(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("team");
    }
}
