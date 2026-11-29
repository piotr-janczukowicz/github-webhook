package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookProjectsV2StatusUpdateDeletedEventTest {

    private static GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder valid() {
        return GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder.builder(
                ProjectsV2StatusUpdateCatalogFixtures.webhookProjectsV2StatusUpdateDeletedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("projectsV2StatusUpdate", valid().projectsV2StatusUpdate(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
