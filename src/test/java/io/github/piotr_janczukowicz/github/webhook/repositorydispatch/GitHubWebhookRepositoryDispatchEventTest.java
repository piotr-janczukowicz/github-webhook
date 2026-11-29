package io.github.piotr_janczukowicz.github.webhook.repositorydispatch;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookRepositoryDispatchEventTest {

    private static GitHubWebhookRepositoryDispatchEventBuilder valid() {
        return GitHubWebhookRepositoryDispatchEventBuilder.builder(
                RepositoryDispatchCatalogFixtures.webhookRepositoryDispatchEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("action", valid().action(null)),
                Arguments.of("branch", valid().branch(null)),
                Arguments.of("installation", valid().installation(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookRepositoryDispatchEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
