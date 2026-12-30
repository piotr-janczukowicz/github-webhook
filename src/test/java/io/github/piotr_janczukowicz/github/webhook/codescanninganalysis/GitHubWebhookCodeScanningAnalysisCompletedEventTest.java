package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCodeScanningAnalysisCompletedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenCodeScanningAnalysisIsNull() {
        final GitHubWebhookCodeScanningAnalysisCompletedEventBuilder builder =
                GitHubWebhookCodeScanningAnalysisCompletedEventBuilder.builder(
                                CodeScanningAnalysisCatalogFixtures.webhookCodeScanningAnalysisCompletedEvent())
                        .codeScanningAnalysis(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("codeScanningAnalysis");
    }
}
