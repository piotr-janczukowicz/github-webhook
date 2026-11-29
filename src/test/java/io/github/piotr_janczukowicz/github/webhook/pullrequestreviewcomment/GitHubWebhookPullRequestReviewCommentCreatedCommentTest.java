package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewCommentCreatedCommentTest {

    private static GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder valid() {
        return GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder.builder(
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedComment());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("links", valid().links(null)),
                Arguments.of("authorAssociation", valid().authorAssociation(null)),
                Arguments.of("body", valid().body(null)),
                Arguments.of("commitId", valid().commitId(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("diffHunk", valid().diffHunk(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("originalCommitId", valid().originalCommitId(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("pullRequestUrl", valid().pullRequestUrl(null)),
                Arguments.of("reactions", valid().reactions(null)),
                Arguments.of("side", valid().side(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
