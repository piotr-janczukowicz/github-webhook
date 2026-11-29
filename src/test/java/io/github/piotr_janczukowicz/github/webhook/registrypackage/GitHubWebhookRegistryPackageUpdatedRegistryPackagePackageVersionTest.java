package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionTest {

    private static GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder valid() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder.builder(
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackagePackageVersion());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("author", valid().author(null)),
                Arguments.of("body", valid().body(null)),
                Arguments.of("bodyHtml", valid().bodyHtml(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("installationCommand", valid().installationCommand(null)),
                Arguments.of("metadata", valid().metadata(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("packageFiles", valid().packageFiles(null)),
                Arguments.of("packageUrl", valid().packageUrl(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("targetCommitish", valid().targetCommitish(null)),
                Arguments.of("targetOid", valid().targetOid(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("version", valid().version(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
