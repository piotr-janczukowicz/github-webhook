package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookWorkflowRunRequestedWorkflowRunTest {

    private static GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder valid() {
        return GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder.builder(
                WorkflowRunCatalogFixtures.webhookWorkflowRunRequestedWorkflowRun());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("artifactsUrl", valid().artifactsUrl(null)),
                Arguments.of("cancelUrl", valid().cancelUrl(null)),
                Arguments.of("checkSuiteNodeId", valid().checkSuiteNodeId(null)),
                Arguments.of("checkSuiteUrl", valid().checkSuiteUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("event", valid().event(null)),
                Arguments.of("headCommit", valid().headCommit(null)),
                Arguments.of("headRepository", valid().headRepository(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("jobsUrl", valid().jobsUrl(null)),
                Arguments.of("logsUrl", valid().logsUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("pullRequests", valid().pullRequests(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("rerunUrl", valid().rerunUrl(null)),
                Arguments.of("runStartedAt", valid().runStartedAt(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("workflowUrl", valid().workflowUrl(null)),
                Arguments.of("displayTitle", valid().displayTitle(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
