package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentReviewCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewApprovedEventIsCopied() {
        final GitHubWebhookDeploymentReviewApprovedEvent fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedEvent();

        assertThat(GitHubWebhookDeploymentReviewApprovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewApprovedReviewerIsCopied() {
        final GitHubWebhookDeploymentReviewApprovedReviewer fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedReviewer();

        assertThat(GitHubWebhookDeploymentReviewApprovedReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewApprovedWorkflowJobRunIsCopied() {
        final GitHubWebhookDeploymentReviewApprovedWorkflowJobRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedWorkflowJobRun();

        assertThat(GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewApprovedWorkflowJobRunsItemIsCopied() {
        final GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedWorkflowJobRunsItem();

        assertThat(GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRejectedEventIsCopied() {
        final GitHubWebhookDeploymentReviewRejectedEvent fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRejectedEvent();

        assertThat(GitHubWebhookDeploymentReviewRejectedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRejectedWorkflowJobRunIsCopied() {
        final GitHubWebhookDeploymentReviewRejectedWorkflowJobRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRejectedWorkflowJobRun();

        assertThat(GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRejectedWorkflowRunIsCopied() {
        final GitHubWebhookDeploymentReviewRejectedWorkflowRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRejectedWorkflowRun();

        assertThat(GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRequestedEventIsCopied() {
        final GitHubWebhookDeploymentReviewRequestedEvent fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedEvent();

        assertThat(GitHubWebhookDeploymentReviewRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRequestedReviewerIsCopied() {
        final GitHubWebhookDeploymentReviewRequestedReviewer fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedReviewer();

        assertThat(GitHubWebhookDeploymentReviewRequestedReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRequestedReviewerValueIsCopied() {
        final GitHubWebhookDeploymentReviewRequestedReviewerValue fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedReviewerValue();

        assertThat(GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentReviewRequestedWorkflowJobRunIsCopied() {
        final GitHubWebhookDeploymentReviewRequestedWorkflowJobRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedWorkflowJobRun();

        assertThat(GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentWorkflowRunIsCopied() {
        final GitHubWebhookDeploymentWorkflowRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentWorkflowRun();

        assertThat(GitHubWebhookDeploymentWorkflowRunBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentWorkflowRunHeadRepositoryIsCopied() {
        final GitHubWebhookDeploymentWorkflowRunHeadRepository fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentWorkflowRunHeadRepository();

        assertThat(GitHubWebhookDeploymentWorkflowRunHeadRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
