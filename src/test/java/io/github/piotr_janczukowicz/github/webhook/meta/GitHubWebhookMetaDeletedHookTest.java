package io.github.piotr_janczukowicz.github.webhook.meta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMetaDeletedHookTest {

    private static GitHubWebhookMetaDeletedHookBuilder valid() {
        return GitHubWebhookMetaDeletedHookBuilder.builder(MetaCatalogFixtures.webhookMetaDeletedHook());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("config", valid().config(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("events", valid().events(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMetaDeletedHookBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
