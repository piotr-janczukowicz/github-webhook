package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookWorkflowRunPullRequestTest {

    private static GitHubWebhookWorkflowRunPullRequestBuilder valid() {
        return GitHubWebhookWorkflowRunPullRequestBuilder.builder(
                WorkflowRunCatalogFixtures.webhookWorkflowRunPullRequest());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("base", valid().base(null)),
                Arguments.of("head", valid().head(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookWorkflowRunPullRequestBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
