package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestTest {

    private static GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestBuilder valid() {
        return GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestBuilder.builder(
                PullRequestCatalogFixtures.webhookPullRequestReviewRequestRemovedRequestedTeamPullRequest());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("links", valid().links(null)),
                Arguments.of("assignees", valid().assignees(null)),
                Arguments.of("authorAssociation", valid().authorAssociation(null)),
                Arguments.of("base", valid().base(null)),
                Arguments.of("commentsUrl", valid().commentsUrl(null)),
                Arguments.of("commitsUrl", valid().commitsUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("diffUrl", valid().diffUrl(null)),
                Arguments.of("head", valid().head(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("issueUrl", valid().issueUrl(null)),
                Arguments.of("labels", valid().labels(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("patchUrl", valid().patchUrl(null)),
                Arguments.of("requestedReviewers", valid().requestedReviewers(null)),
                Arguments.of("requestedTeams", valid().requestedTeams(null)),
                Arguments.of("reviewCommentUrl", valid().reviewCommentUrl(null)),
                Arguments.of("reviewCommentsUrl", valid().reviewCommentsUrl(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("statusesUrl", valid().statusesUrl(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequestBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
