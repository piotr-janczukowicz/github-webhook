package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDeploymentReviewRequestedWorkflowJobRunTest {

    private static GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder valid() {
        return GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder.builder(
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedWorkflowJobRun());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
