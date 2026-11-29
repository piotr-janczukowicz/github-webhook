package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewThreadUnresolvedEventTest {

    private static GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder valid() {
        return GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder.builder(
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("pullRequest", valid().pullRequest(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("thread", valid().thread(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
