package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknownTest {

    @Test
    void properties_shouldBeTheBody_whenGiven() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown unknown =
                new GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown(
                        Map.of("unrecognized_field", "unrecognized"));

        assertThat(unknown.properties()).isEqualTo(Map.of("unrecognized_field", "unrecognized"));
    }

    @Test
    void constructor_shouldCopyTheBodyKeepingNulls_whenGiven() {
        final Map<String, Object> body = new HashMap<>();
        body.put("unrecognized_field", null);
        final GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown unknown =
                new GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown(body);

        body.put("other", "value");

        assertThat(unknown.properties())
                .containsOnlyKeys("unrecognized_field")
                .containsEntry("unrecognized_field", null);
    }

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }
}
