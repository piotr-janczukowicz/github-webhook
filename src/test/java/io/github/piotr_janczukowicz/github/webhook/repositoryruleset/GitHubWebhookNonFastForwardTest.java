package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNonFastForwardTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubWebhookNonFastForwardBuilder builder = GitHubWebhookNonFastForwardBuilder.builder(
                        RepositoryRulesetCatalogFixtures.webhookNonFastForward())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
