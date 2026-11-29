package io.github.piotr_janczukowicz.github.webhook.status;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookStatusCommitTest {

    private static GitHubWebhookStatusCommitBuilder valid() {
        return GitHubWebhookStatusCommitBuilder.builder(StatusCatalogFixtures.webhookStatusCommit());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("commentsUrl", valid().commentsUrl(null)),
                Arguments.of("commit", valid().commit(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("parents", valid().parents(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookStatusCommitBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
