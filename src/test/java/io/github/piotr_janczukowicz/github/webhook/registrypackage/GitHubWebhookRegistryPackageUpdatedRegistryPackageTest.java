package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookRegistryPackageUpdatedRegistryPackageTest {

    private static GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder valid() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder.builder(
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackage());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("ecosystem", valid().ecosystem(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("namespace", valid().namespace(null)),
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("packageType", valid().packageType(null)),
                Arguments.of("packageVersion", valid().packageVersion(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookRegistryPackageUpdatedRegistryPackageBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
