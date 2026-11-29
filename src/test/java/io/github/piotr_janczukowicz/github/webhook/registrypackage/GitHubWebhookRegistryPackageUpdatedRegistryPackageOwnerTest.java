package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerTest {

    private static GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder valid() {
        return GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder.builder(
                RegistryPackageCatalogFixtures.webhookRegistryPackageUpdatedRegistryPackageOwner());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("avatarUrl", valid().avatarUrl(null)),
                Arguments.of("eventsUrl", valid().eventsUrl(null)),
                Arguments.of("followersUrl", valid().followersUrl(null)),
                Arguments.of("followingUrl", valid().followingUrl(null)),
                Arguments.of("gistsUrl", valid().gistsUrl(null)),
                Arguments.of("gravatarId", valid().gravatarId(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("login", valid().login(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("organizationsUrl", valid().organizationsUrl(null)),
                Arguments.of("receivedEventsUrl", valid().receivedEventsUrl(null)),
                Arguments.of("reposUrl", valid().reposUrl(null)),
                Arguments.of("starredUrl", valid().starredUrl(null)),
                Arguments.of("subscriptionsUrl", valid().subscriptionsUrl(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookRegistryPackageUpdatedRegistryPackageOwnerBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
