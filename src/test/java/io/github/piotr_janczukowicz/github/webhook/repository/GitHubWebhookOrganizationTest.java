package io.github.piotr_janczukowicz.github.webhook.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookOrganizationTest {

    private static GitHubWebhookOrganizationBuilder valid() {
        return GitHubWebhookOrganizationBuilder.builder(RepositoryCatalogFixtures.webhookOrganization());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("avatarUrl", valid().avatarUrl(null)),
                Arguments.of("eventsUrl", valid().eventsUrl(null)),
                Arguments.of("hooksUrl", valid().hooksUrl(null)),
                Arguments.of("issuesUrl", valid().issuesUrl(null)),
                Arguments.of("login", valid().login(null)),
                Arguments.of("membersUrl", valid().membersUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("publicMembersUrl", valid().publicMembersUrl(null)),
                Arguments.of("reposUrl", valid().reposUrl(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookOrganizationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
