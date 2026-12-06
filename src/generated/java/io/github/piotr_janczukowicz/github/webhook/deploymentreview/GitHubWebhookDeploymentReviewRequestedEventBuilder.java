package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;

@Generated
public final class GitHubWebhookDeploymentReviewRequestedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private String environment;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookUser requestor;
    private List<GitHubWebhookDeploymentReviewRequestedReviewer> reviewers;
    private GitHubWebhookSimpleUser sender;
    private String since;
    private GitHubWebhookDeploymentReviewRequestedWorkflowJobRun workflowJobRun;
    private GitHubWebhookDeploymentWorkflowRun workflowRun;

    private GitHubWebhookDeploymentReviewRequestedEventBuilder() {}

    public static GitHubWebhookDeploymentReviewRequestedEventBuilder builder() {
        return new GitHubWebhookDeploymentReviewRequestedEventBuilder();
    }

    public static GitHubWebhookDeploymentReviewRequestedEventBuilder builder(final GitHubWebhookDeploymentReviewRequestedEvent from) {
        return new GitHubWebhookDeploymentReviewRequestedEventBuilder()
                .enterprise(from.enterprise())
                .environment(from.environment())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .requestor(from.requestor())
                .reviewers(from.reviewers())
                .sender(from.sender())
                .since(from.since())
                .workflowJobRun(from.workflowJobRun())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder requestor(final GitHubWebhookUser requestor) {
        this.requestor = requestor;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder reviewers(final List<GitHubWebhookDeploymentReviewRequestedReviewer> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder since(final String since) {
        this.since = since;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder workflowJobRun(final GitHubWebhookDeploymentReviewRequestedWorkflowJobRun workflowJobRun) {
        this.workflowJobRun = workflowJobRun;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEventBuilder workflowRun(final GitHubWebhookDeploymentWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookDeploymentReviewRequestedEvent build() {
        return new GitHubWebhookDeploymentReviewRequestedEvent(enterprise, environment, installation, organization, repository, requestor, reviewers, sender, since, workflowJobRun, workflowRun);
    }
}
