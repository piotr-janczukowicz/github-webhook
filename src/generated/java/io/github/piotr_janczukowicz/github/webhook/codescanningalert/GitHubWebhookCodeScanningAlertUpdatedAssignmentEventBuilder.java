package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder {

    private GitHubWebhookCodeScanningAlertAppearedInBranchAlert alert;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder() {}

    public static GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder builder() {
        return new GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder();
    }

    public static GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder builder(final GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent from) {
        return new GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder()
                .alert(from.alert())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder alert(final GitHubWebhookCodeScanningAlertAppearedInBranchAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent build() {
        return new GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent(alert, enterprise, installation, organization, repository, sender);
    }
}
