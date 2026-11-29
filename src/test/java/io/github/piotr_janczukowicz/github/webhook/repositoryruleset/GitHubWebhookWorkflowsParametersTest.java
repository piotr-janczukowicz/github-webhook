package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookWorkflowsParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowsIsNull() {
        final GitHubWebhookWorkflowsParametersBuilder builder = GitHubWebhookWorkflowsParametersBuilder.builder(
                        RepositoryRulesetCatalogFixtures.webhookWorkflowsParameters())
                .workflows(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflows");
    }
}
