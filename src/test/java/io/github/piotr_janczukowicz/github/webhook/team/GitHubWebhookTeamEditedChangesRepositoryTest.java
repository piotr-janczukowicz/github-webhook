package io.github.piotr_janczukowicz.github.webhook.team;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookTeamEditedChangesRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenPermissionsIsNull() {
        final GitHubWebhookTeamEditedChangesRepositoryBuilder builder =
                GitHubWebhookTeamEditedChangesRepositoryBuilder.builder(
                                TeamCatalogFixtures.webhookTeamEditedChangesRepository())
                        .permissions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permissions");
    }
}
