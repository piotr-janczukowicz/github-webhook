package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventTest {

    private static GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder valid() {
        return GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder.builder(
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedTeamEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("pullRequest", valid().pullRequest(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("requestedTeam", valid().requestedTeam(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
