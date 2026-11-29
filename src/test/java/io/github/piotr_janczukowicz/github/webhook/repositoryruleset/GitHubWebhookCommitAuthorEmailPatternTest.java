package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCommitAuthorEmailPatternTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubWebhookCommitAuthorEmailPatternBuilder builder =
                GitHubWebhookCommitAuthorEmailPatternBuilder.builder(
                                RepositoryRulesetCatalogFixtures.webhookCommitAuthorEmailPattern())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
