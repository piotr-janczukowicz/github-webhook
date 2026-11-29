package io.github.piotr_janczukowicz.github.webhook.create;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCreateEventTest {

    private static GitHubWebhookCreateEventBuilder valid() {
        return GitHubWebhookCreateEventBuilder.builder(CreateCatalogFixtures.webhookCreateEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("masterBranch", valid().masterBranch(null)),
                Arguments.of("pusherType", valid().pusherType(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("refType", valid().refType(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookCreateEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
