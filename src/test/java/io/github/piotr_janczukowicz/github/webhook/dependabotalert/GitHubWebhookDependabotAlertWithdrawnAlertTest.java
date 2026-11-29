package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDependabotAlertWithdrawnAlertTest {

    private static GitHubWebhookDependabotAlertWithdrawnAlertBuilder valid() {
        return GitHubWebhookDependabotAlertWithdrawnAlertBuilder.builder(
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlert());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("dependency", valid().dependency(null)),
                Arguments.of("securityAdvisory", valid().securityAdvisory(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("withdrawnAt", valid().withdrawnAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookDependabotAlertWithdrawnAlertBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
