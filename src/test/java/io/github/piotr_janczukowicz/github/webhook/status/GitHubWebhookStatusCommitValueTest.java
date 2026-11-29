package io.github.piotr_janczukowicz.github.webhook.status;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookStatusCommitValueTest {

    private static GitHubWebhookStatusCommitValueBuilder valid() {
        return GitHubWebhookStatusCommitValueBuilder.builder(StatusCatalogFixtures.webhookStatusCommitValue());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("author", valid().author(null)),
                Arguments.of("committer", valid().committer(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("tree", valid().tree(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("verification", valid().verification(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookStatusCommitValueBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
