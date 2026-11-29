package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionTest {

    private static GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder valid() {
        return GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder.builder(
                RegistryPackageCatalogFixtures.webhookRegistryPackagePublishedRegistryPackagePackageVersion());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("description", valid().description(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("installationCommand", valid().installationCommand(null)),
                Arguments.of("metadata", valid().metadata(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("packageFiles", valid().packageFiles(null)),
                Arguments.of("packageUrl", valid().packageUrl(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("version", valid().version(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
