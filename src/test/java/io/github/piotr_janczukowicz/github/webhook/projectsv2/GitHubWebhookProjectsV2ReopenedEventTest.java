package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookProjectsV2ReopenedEventTest {

    private static GitHubWebhookProjectsV2ReopenedEventBuilder valid() {
        return GitHubWebhookProjectsV2ReopenedEventBuilder.builder(
                ProjectsV2CatalogFixtures.webhookProjectsV2ReopenedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("projectsV2", valid().projectsV2(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookProjectsV2ReopenedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
