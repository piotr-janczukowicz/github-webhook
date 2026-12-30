package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTest {

    private static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder valid() {
        return GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder.builder(
                CodeScanningAnalysisCatalogFixtures.webhookCodeScanningAnalysisCompletedCodeScanningAnalysis());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("conclusion", valid().conclusion(null)),
                Arguments.of("sarifId", valid().sarifId(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("commitSha", valid().commitSha(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
