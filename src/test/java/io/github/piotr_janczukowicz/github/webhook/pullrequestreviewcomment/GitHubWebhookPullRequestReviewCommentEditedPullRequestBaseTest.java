package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseTest {

    private static GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder valid() {
        return GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder.builder(
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequestBase());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("label", valid().label(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("repo", valid().repo(null)),
                Arguments.of("sha", valid().sha(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
