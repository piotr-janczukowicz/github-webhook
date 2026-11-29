package io.github.piotr_janczukowicz.github.webhook.deployment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDeploymentTest {

    private static GitHubWebhookDeploymentBuilder valid() {
        return GitHubWebhookDeploymentBuilder.builder(DeploymentCatalogFixtures.webhookDeployment());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("originalEnvironment", valid().originalEnvironment(null)),
                Arguments.of("payload", valid().payload(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("statusesUrl", valid().statusesUrl(null)),
                Arguments.of("task", valid().task(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookDeploymentBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
