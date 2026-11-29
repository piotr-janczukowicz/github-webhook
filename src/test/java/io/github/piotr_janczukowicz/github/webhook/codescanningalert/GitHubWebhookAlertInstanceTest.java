package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookAlertInstanceTest {

    private static GitHubWebhookAlertInstanceBuilder valid() {
        return GitHubWebhookAlertInstanceBuilder.builder(CodeScanningAlertCatalogFixtures.webhookAlertInstance());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("analysisKey", valid().analysisKey(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("state", valid().state(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookAlertInstanceBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
