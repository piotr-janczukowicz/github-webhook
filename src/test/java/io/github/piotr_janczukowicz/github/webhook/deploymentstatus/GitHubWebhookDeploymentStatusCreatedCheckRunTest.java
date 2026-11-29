package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDeploymentStatusCreatedCheckRunTest {

    private static GitHubWebhookDeploymentStatusCreatedCheckRunBuilder valid() {
        return GitHubWebhookDeploymentStatusCreatedCheckRunBuilder.builder(
                DeploymentStatusCatalogFixtures.webhookDeploymentStatusCreatedCheckRun());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("detailsUrl", valid().detailsUrl(null)),
                Arguments.of("externalId", valid().externalId(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("startedAt", valid().startedAt(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookDeploymentStatusCreatedCheckRunBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
