package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamTest {

    private static GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder valid() {
        return GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder.builder(
                CommonCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("membersUrl", valid().membersUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("permission", valid().permission(null)),
                Arguments.of("privacy", valid().privacy(null)),
                Arguments.of("repositoriesUrl", valid().repositoriesUrl(null)),
                Arguments.of("slug", valid().slug(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeamBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
