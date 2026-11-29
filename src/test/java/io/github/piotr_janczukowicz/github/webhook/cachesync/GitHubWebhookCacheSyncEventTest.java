package io.github.piotr_janczukowicz.github.webhook.cachesync;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCacheSyncEventTest {

    private static GitHubWebhookCacheSyncEventBuilder valid() {
        return GitHubWebhookCacheSyncEventBuilder.builder(CacheSyncCatalogFixtures.webhookCacheSyncEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("after", valid().after(null)),
                Arguments.of("before", valid().before(null)),
                Arguments.of("cacheLocation", valid().cacheLocation(null)),
                Arguments.of("ref", valid().ref(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookCacheSyncEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
