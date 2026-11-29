package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCodeScanningParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenCodeScanningToolsIsNull() {
        final GitHubWebhookCodeScanningParametersBuilder builder = GitHubWebhookCodeScanningParametersBuilder.builder(
                        RepositoryRulesetCatalogFixtures.webhookCodeScanningParameters())
                .codeScanningTools(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("codeScanningTools");
    }
}
