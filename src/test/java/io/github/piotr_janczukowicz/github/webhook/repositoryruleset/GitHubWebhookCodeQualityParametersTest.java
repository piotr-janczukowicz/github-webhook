package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCodeQualityParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenSeverityIsNull() {
        final GitHubWebhookCodeQualityParametersBuilder builder = GitHubWebhookCodeQualityParametersBuilder.builder(
                        RepositoryRulesetCatalogFixtures.webhookCodeQualityParameters())
                .severity(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("severity");
    }
}
