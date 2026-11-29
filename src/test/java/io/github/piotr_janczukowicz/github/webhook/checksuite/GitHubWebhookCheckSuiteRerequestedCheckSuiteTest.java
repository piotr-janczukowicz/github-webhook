package io.github.piotr_janczukowicz.github.webhook.checksuite;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCheckSuiteRerequestedCheckSuiteTest {

    private static GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder valid() {
        return GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder.builder(
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedCheckSuite());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("app", valid().app(null)),
                Arguments.of("checkRunsUrl", valid().checkRunsUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("headCommit", valid().headCommit(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("pullRequests", valid().pullRequests(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
