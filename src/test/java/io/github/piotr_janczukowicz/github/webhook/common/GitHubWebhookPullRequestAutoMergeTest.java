package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPullRequestAutoMergeTest {

    @Test
    void constructor_shouldRefuseNull_whenMergeMethodIsNull() {
        final GitHubWebhookPullRequestAutoMergeBuilder builder = GitHubWebhookPullRequestAutoMergeBuilder.builder(
                        CommonCatalogFixtures.webhookPullRequestAutoMerge())
                .mergeMethod(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mergeMethod");
    }
}
