package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDeploymentReviewRequestedEventTest {

    private static GitHubWebhookDeploymentReviewRequestedEventBuilder valid() {
        return GitHubWebhookDeploymentReviewRequestedEventBuilder.builder(
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("reviewers", valid().reviewers(null)),
                Arguments.of("sender", valid().sender(null)),
                Arguments.of("since", valid().since(null)),
                Arguments.of("workflowJobRun", valid().workflowJobRun(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookDeploymentReviewRequestedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
