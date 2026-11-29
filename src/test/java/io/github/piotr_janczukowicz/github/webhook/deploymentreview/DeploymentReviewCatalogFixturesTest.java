package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentReviewCatalogFixturesTest {

    @Test
    void webhookDeploymentReviewApprovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewApprovedEvent fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedEvent();

        assertThat(GitHubWebhookDeploymentReviewApprovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewApprovedReviewer_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewApprovedReviewer fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedReviewer();

        assertThat(GitHubWebhookDeploymentReviewApprovedReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewApprovedWorkflowJobRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewApprovedWorkflowJobRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedWorkflowJobRun();

        assertThat(GitHubWebhookDeploymentReviewApprovedWorkflowJobRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewApprovedWorkflowJobRunsItem_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewApprovedWorkflowJobRunsItem();

        assertThat(GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRejectedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRejectedEvent fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRejectedEvent();

        assertThat(GitHubWebhookDeploymentReviewRejectedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRejectedWorkflowJobRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRejectedWorkflowJobRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRejectedWorkflowJobRun();

        assertThat(GitHubWebhookDeploymentReviewRejectedWorkflowJobRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRejectedWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRejectedWorkflowRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRejectedWorkflowRun();

        assertThat(GitHubWebhookDeploymentReviewRejectedWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRequestedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRequestedEvent fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedEvent();

        assertThat(GitHubWebhookDeploymentReviewRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRequestedReviewer_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRequestedReviewer fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedReviewer();

        assertThat(GitHubWebhookDeploymentReviewRequestedReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRequestedReviewerValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRequestedReviewerValue fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedReviewerValue();

        assertThat(GitHubWebhookDeploymentReviewRequestedReviewerValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentReviewRequestedWorkflowJobRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentReviewRequestedWorkflowJobRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentReviewRequestedWorkflowJobRun();

        assertThat(GitHubWebhookDeploymentReviewRequestedWorkflowJobRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentWorkflowRun fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentWorkflowRun();

        assertThat(GitHubWebhookDeploymentWorkflowRunBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDeploymentWorkflowRunHeadRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeploymentWorkflowRunHeadRepository fixture =
                DeploymentReviewCatalogFixtures.webhookDeploymentWorkflowRunHeadRepository();

        assertThat(GitHubWebhookDeploymentWorkflowRunHeadRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
