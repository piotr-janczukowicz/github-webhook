package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPackagePublishedPackagePackageVersionPackageFileTest {

    private static GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder valid() {
        return GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder.builder(
                CommonCatalogFixtures.webhookPackagePublishedPackagePackageVersionPackageFile());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("contentType", valid().contentType(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("downloadUrl", valid().downloadUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookPackagePublishedPackagePackageVersionPackageFileBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
