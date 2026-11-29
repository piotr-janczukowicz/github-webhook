package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPersonalAccessTokenRequestTest {

    private static GitHubWebhookPersonalAccessTokenRequestBuilder valid() {
        return GitHubWebhookPersonalAccessTokenRequestBuilder.builder(
                PersonalAccessTokenRequestCatalogFixtures.webhookPersonalAccessTokenRequest());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("permissionsAdded", valid().permissionsAdded(null)),
                Arguments.of("permissionsUpgraded", valid().permissionsUpgraded(null)),
                Arguments.of("permissionsResult", valid().permissionsResult(null)),
                Arguments.of("repositorySelection", valid().repositorySelection(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("tokenName", valid().tokenName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPersonalAccessTokenRequestBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
