package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookWorkflowJobTest {

    private static GitHubWebhookWorkflowJobBuilder valid() {
        return GitHubWebhookWorkflowJobBuilder.builder(WorkflowJobCatalogFixtures.webhookWorkflowJob());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("checkRunUrl", valid().checkRunUrl(null)),
                Arguments.of("completedAt", valid().completedAt(null)),
                Arguments.of("conclusion", valid().conclusion(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("labels", valid().labels(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("runUrl", valid().runUrl(null)),
                Arguments.of("startedAt", valid().startedAt(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("steps", valid().steps(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookWorkflowJobBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
