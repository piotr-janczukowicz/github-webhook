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
public final class GitHubWebhookDeploymentReviewApprovedEventBuilder {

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
    private List<GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem> workflowJobRuns;
    private GitHubWebhookDeploymentWorkflowRun workflowRun;

    private GitHubWebhookDeploymentReviewApprovedEventBuilder() {}

    public static GitHubWebhookDeploymentReviewApprovedEventBuilder builder() {
        return new GitHubWebhookDeploymentReviewApprovedEventBuilder();
    }

    public static GitHubWebhookDeploymentReviewApprovedEventBuilder builder(final GitHubWebhookDeploymentReviewApprovedEvent from) {
        return new GitHubWebhookDeploymentReviewApprovedEventBuilder()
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

    public GitHubWebhookDeploymentReviewApprovedEventBuilder approver(final GitHubWebhookDeploymentReviewApprovedApprover approver) {
        this.approver = approver;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder reviewers(final List<GitHubWebhookDeploymentReviewApprovedReviewer> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder since(final String since) {
        this.since = since;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder workflowJobRun(final GitHubWebhookDeploymentReviewApprovedWorkflowJobRun workflowJobRun) {
        this.workflowJobRun = workflowJobRun;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder workflowJobRuns(final List<GitHubWebhookDeploymentReviewApprovedWorkflowJobRunsItem> workflowJobRuns) {
        this.workflowJobRuns = workflowJobRuns;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEventBuilder workflowRun(final GitHubWebhookDeploymentWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookDeploymentReviewApprovedEvent build() {
        return new GitHubWebhookDeploymentReviewApprovedEvent(approver, comment, enterprise, installation, organization, repository, reviewers, sender, since, workflowJobRun, workflowJobRuns, workflowRun);
    }
}
