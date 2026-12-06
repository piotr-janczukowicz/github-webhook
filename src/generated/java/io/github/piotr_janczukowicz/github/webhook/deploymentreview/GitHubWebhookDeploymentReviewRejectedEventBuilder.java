package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookDeploymentReviewRejectedEventBuilder {

    private GitHubWebhookDeploymentReviewApprovedApprover approver;
    private String comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private List<GitHubWebhookDeploymentReviewApprovedReviewer> reviewers;
    private GitHubWebhookSimpleUser sender;
    private String since;
    private GitHubWebhookDeploymentReviewApprovedWorkflowJobRun workflowJobRun;
    private List<GitHubWebhookDeploymentReviewRejectedWorkflowJobRun> workflowJobRuns;
    private GitHubWebhookDeploymentReviewRejectedWorkflowRun workflowRun;

    private GitHubWebhookDeploymentReviewRejectedEventBuilder() {}

    public static GitHubWebhookDeploymentReviewRejectedEventBuilder builder() {
        return new GitHubWebhookDeploymentReviewRejectedEventBuilder();
    }

    public static GitHubWebhookDeploymentReviewRejectedEventBuilder builder(final GitHubWebhookDeploymentReviewRejectedEvent from) {
        return new GitHubWebhookDeploymentReviewRejectedEventBuilder()
                .approver(from.approver())
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .reviewers(from.reviewers())
                .sender(from.sender())
                .since(from.since())
                .workflowJobRun(from.workflowJobRun())
                .workflowJobRuns(from.workflowJobRuns())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder approver(final GitHubWebhookDeploymentReviewApprovedApprover approver) {
        this.approver = approver;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder reviewers(final List<GitHubWebhookDeploymentReviewApprovedReviewer> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder since(final String since) {
        this.since = since;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder workflowJobRun(final GitHubWebhookDeploymentReviewApprovedWorkflowJobRun workflowJobRun) {
        this.workflowJobRun = workflowJobRun;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder workflowJobRuns(final List<GitHubWebhookDeploymentReviewRejectedWorkflowJobRun> workflowJobRuns) {
        this.workflowJobRuns = workflowJobRuns;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEventBuilder workflowRun(final GitHubWebhookDeploymentReviewRejectedWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookDeploymentReviewRejectedEvent build() {
        return new GitHubWebhookDeploymentReviewRejectedEvent(approver, comment, enterprise, installation, organization, repository, reviewers, sender, since, workflowJobRun, workflowJobRuns, workflowRun);
    }
}
