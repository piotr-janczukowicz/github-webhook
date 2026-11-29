package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPackagePublishedPackagePackageVersionReleaseTest {

    private static GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder valid() {
        return GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder.builder(
                PackageCatalogFixtures.webhookPackagePublishedPackagePackageVersionRelease());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("publishedAt", valid().publishedAt(null)),
                Arguments.of("tagName", valid().tagName(null)),
                Arguments.of("targetCommitish", valid().targetCommitish(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPackagePublishedPackagePackageVersionReleaseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
