package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder builder =
                GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder.builder(
                                CodeScanningAnalysisCatalogFixtures
                                        .webhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
