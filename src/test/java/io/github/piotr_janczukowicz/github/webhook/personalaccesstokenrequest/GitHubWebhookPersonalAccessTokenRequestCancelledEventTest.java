package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPersonalAccessTokenRequestCancelledEventTest {

    private static GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder valid() {
        return GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder.builder(
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequestCancelledEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("personalAccessTokenRequest", valid().personalAccessTokenRequest(null)),
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("sender", valid().sender(null)),
                Arguments.of("installation", valid().installation(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPersonalAccessTokenRequestCancelledEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
