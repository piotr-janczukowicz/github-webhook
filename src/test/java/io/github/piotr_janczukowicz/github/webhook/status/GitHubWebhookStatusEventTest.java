package io.github.piotr_janczukowicz.github.webhook.status;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookStatusEventTest {

    private static GitHubWebhookStatusEventBuilder valid() {
        return GitHubWebhookStatusEventBuilder.builder(StatusCatalogFixtures.webhookStatusEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("branches", valid().branches(null)),
                Arguments.of("commit", valid().commit(null)),
                Arguments.of("context", valid().context(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("sender", valid().sender(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookStatusEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
