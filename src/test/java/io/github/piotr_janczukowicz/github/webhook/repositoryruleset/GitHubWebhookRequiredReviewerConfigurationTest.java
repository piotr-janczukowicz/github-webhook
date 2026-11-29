package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookRequiredReviewerConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenFilePatternsIsNull() {
        final GitHubWebhookRequiredReviewerConfigurationBuilder builder =
                GitHubWebhookRequiredReviewerConfigurationBuilder.builder(
                                RepositoryRulesetCatalogFixtures.webhookRequiredReviewerConfiguration())
                        .filePatterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePatterns");
    }

    @Test
    void constructor_shouldRefuseNull_whenReviewerIsNull() {
        final GitHubWebhookRequiredReviewerConfigurationBuilder builder =
                GitHubWebhookRequiredReviewerConfigurationBuilder.builder(
                                RepositoryRulesetCatalogFixtures.webhookRequiredReviewerConfiguration())
                        .reviewer(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reviewer");
    }
}
