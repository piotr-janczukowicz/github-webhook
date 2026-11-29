package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookInstallationCreatedRepositoryTest {

    private static GitHubWebhookInstallationCreatedRepositoryBuilder valid() {
        return GitHubWebhookInstallationCreatedRepositoryBuilder.builder(
                CommonCatalogFixtures.webhookInstallationCreatedRepository());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fullName", valid().fullName(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeId", valid().nodeId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookInstallationCreatedRepositoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
