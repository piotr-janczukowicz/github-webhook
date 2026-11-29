package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookInstallationRepositoriesRemovedEventTest {

    private static GitHubWebhookInstallationRepositoriesRemovedEventBuilder valid() {
        return GitHubWebhookInstallationRepositoriesRemovedEventBuilder.builder(
                InstallationRepositoriesCatalogFixtures.webhookInstallationRepositoriesRemovedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("installation", valid().installation(null)),
                Arguments.of("repositoriesAdded", valid().repositoriesAdded(null)),
                Arguments.of("repositoriesRemoved", valid().repositoriesRemoved(null)),
                Arguments.of("repositorySelection", valid().repositorySelection(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookInstallationRepositoriesRemovedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
