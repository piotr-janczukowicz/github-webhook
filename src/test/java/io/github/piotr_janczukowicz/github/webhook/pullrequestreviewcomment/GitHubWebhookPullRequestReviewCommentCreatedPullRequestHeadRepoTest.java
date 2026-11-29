package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoTest {

    private static GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoBuilder valid() {
        return GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoBuilder.builder(
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestHeadRepo());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("archiveUrl", valid().archiveUrl(null)),
                Arguments.of("assigneesUrl", valid().assigneesUrl(null)),
                Arguments.of("blobsUrl", valid().blobsUrl(null)),
                Arguments.of("branchesUrl", valid().branchesUrl(null)),
                Arguments.of("cloneUrl", valid().cloneUrl(null)),
                Arguments.of("collaboratorsUrl", valid().collaboratorsUrl(null)),
                Arguments.of("commentsUrl", valid().commentsUrl(null)),
                Arguments.of("commitsUrl", valid().commitsUrl(null)),
                Arguments.of("compareUrl", valid().compareUrl(null)),
                Arguments.of("contentsUrl", valid().contentsUrl(null)),
                Arguments.of("contributorsUrl", valid().contributorsUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("defaultBranch", valid().defaultBranch(null)),
                Arguments.of("deploymentsUrl", valid().deploymentsUrl(null)),
                Arguments.of("downloadsUrl", valid().downloadsUrl(null)),
                Arguments.of("eventsUrl", valid().eventsUrl(null)),
                Arguments.of("forksUrl", valid().forksUrl(null)),
                Arguments.of("fullName", valid().fullName(null)),
                Arguments.of("gitCommitsUrl", valid().gitCommitsUrl(null)),
                Arguments.of("gitRefsUrl", valid().gitRefsUrl(null)),
                Arguments.of("gitTagsUrl", valid().gitTagsUrl(null)),
                Arguments.of("gitUrl", valid().gitUrl(null)),
                Arguments.of("hooksUrl", valid().hooksUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("issueCommentUrl", valid().issueCommentUrl(null)),
                Arguments.of("issueEventsUrl", valid().issueEventsUrl(null)),
                Arguments.of("issuesUrl", valid().issuesUrl(null)),
                Arguments.of("keysUrl", valid().keysUrl(null)),
                Arguments.of("labelsUrl", valid().labelsUrl(null)),
                Arguments.of("languagesUrl", valid().languagesUrl(null)),
                Arguments.of("mergesUrl", valid().mergesUrl(null)),
                Arguments.of("milestonesUrl", valid().milestonesUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("notificationsUrl", valid().notificationsUrl(null)),
                Arguments.of("pullsUrl", valid().pullsUrl(null)),
                Arguments.of("releasesUrl", valid().releasesUrl(null)),
                Arguments.of("sshUrl", valid().sshUrl(null)),
                Arguments.of("stargazersUrl", valid().stargazersUrl(null)),
                Arguments.of("statusesUrl", valid().statusesUrl(null)),
                Arguments.of("subscribersUrl", valid().subscribersUrl(null)),
                Arguments.of("subscriptionUrl", valid().subscriptionUrl(null)),
                Arguments.of("svnUrl", valid().svnUrl(null)),
                Arguments.of("tagsUrl", valid().tagsUrl(null)),
                Arguments.of("teamsUrl", valid().teamsUrl(null)),
                Arguments.of("topics", valid().topics(null)),
                Arguments.of("treesUrl", valid().treesUrl(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("visibility", valid().visibility(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
