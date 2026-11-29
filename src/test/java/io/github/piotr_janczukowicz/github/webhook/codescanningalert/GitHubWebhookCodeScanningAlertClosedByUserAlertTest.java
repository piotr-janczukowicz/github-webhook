package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCodeScanningAlertClosedByUserAlertTest {

    private static GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder valid() {
        return GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder.builder(
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertClosedByUserAlert());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("dismissedAt", valid().dismissedAt(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("rule", valid().rule(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("tool", valid().tool(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
