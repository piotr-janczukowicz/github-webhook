package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeploymentWorkflowRunConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDeploymentWorkflowRunConclusion> {

    GitHubWebhookDeploymentWorkflowRunConclusionTest() {
        super(
                GitHubWebhookDeploymentWorkflowRunConclusion.class,
                GitHubWebhookDeploymentWorkflowRunConclusion::of,
                GitHubWebhookDeploymentWorkflowRunConclusion::value,
                "unknown-value",
                GitHubWebhookDeploymentWorkflowRunConclusion.UNRECOGNIZED);
    }
}
