package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPackageUpdatedPackageRegistryTest {

    private static GitHubWebhookPackageUpdatedPackageRegistryBuilder valid() {
        return GitHubWebhookPackageUpdatedPackageRegistryBuilder.builder(
                PackageCatalogFixtures.webhookPackageUpdatedPackageRegistry());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("aboutUrl", valid().aboutUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("vendor", valid().vendor(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPackageUpdatedPackageRegistryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
