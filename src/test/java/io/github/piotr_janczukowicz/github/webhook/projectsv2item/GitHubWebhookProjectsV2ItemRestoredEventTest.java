package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookProjectsV2ItemRestoredEventTest {

    private static GitHubWebhookProjectsV2ItemRestoredEventBuilder valid() {
        return GitHubWebhookProjectsV2ItemRestoredEventBuilder.builder(
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemRestoredEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("changes", valid().changes(null)),
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("projectsV2Item", valid().projectsV2Item(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookProjectsV2ItemRestoredEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
