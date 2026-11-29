package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDeploymentStatusCreatedDeploymentStatusTest {

    private static GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder valid() {
        return GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder.builder(
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedDeploymentStatus());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("deploymentUrl", valid().deploymentUrl(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("targetUrl", valid().targetUrl(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
